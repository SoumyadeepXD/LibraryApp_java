package ui;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.Book;
import model.CentralLibrary;
import model.IssueManager;

public class BooksViewController implements LibraryContextAware {
    @FXML
    private TextField barcodeField;

    @FXML
    private TextArea outputArea;

    private CentralLibrary library;
    private IssueManager issueManager;

    @Override
    public void setContext(CentralLibrary library, IssueManager issueManager) {
        this.library = library;
        this.issueManager = issueManager;
    }

    @FXML
    private void searchBook() {
        String barcode = barcodeField.getText();
        if (barcode == null || barcode.isBlank()) {
            outputArea.setText("Enter a book barcode.");
            return;
        }

        Book book = library.findBook(barcode.trim());
        if (book == null) {
            outputArea.setText("Book Not Found");
            return;
        }

        outputArea.setText(book.getDetails() + "\nInventory: " + issueManager.getInventoryStatus(book.getId()));
    }
}
