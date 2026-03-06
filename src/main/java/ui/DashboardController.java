package ui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import model.Book;
import model.CentralLibrary;
import model.IssueManager;

public class DashboardController {
    private static final int DEFAULT_STOCK = 3;

    @FXML
    private StackPane contentArea;

    private final CentralLibrary library = new CentralLibrary();
    private final IssueManager issueManager = new IssueManager();

    @FXML
    public void initialize() {
        try {
            library.loadBooks();
            library.loadMembers();
            seedInventory();
            openBooks();
        } catch (Exception e) {
            showError("Failed to initialize library data: " + e.getMessage());
        }
    }

    private void loadView(String name) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/" + name + ".fxml"));
            Node node = loader.load();
            Object controller = loader.getController();
            if (controller instanceof LibraryContextAware contextAware) {
                contextAware.setContext(library, issueManager);
            }
            contentArea.getChildren().setAll(node);
        } catch (Exception e) {
            showError("Unable to load view '" + name + "': " + e.getMessage());
        }
    }

    public void openBooks()   { loadView("books"); }
    public void openMembers() { loadView("members"); }
    public void openIssue()   { loadView("issue_return"); }
    public void openLogs()    { loadView("logs"); }

    private void seedInventory() {
        for (Book book : library.getBooks()) {
            int copies = "101".equals(book.getId()) ? 5 : DEFAULT_STOCK;
            issueManager.addInventory(book.getId(), copies);
        }
    }

    private void showError(String message) {
        contentArea.getChildren().setAll(new Label(message));
    }
}
