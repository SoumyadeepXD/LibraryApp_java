package ui;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.CentralLibrary;
import model.IssueManager;

public class IssueReturnViewController implements LibraryContextAware {
    @FXML
    private TextField issueBookField;

    @FXML
    private TextField issueMemberField;

    @FXML
    private TextField returnBookField;

    @FXML
    private TextField returnMemberField;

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
    private void issueBook() {
        String bookId = issueBookField.getText();
        String memberId = issueMemberField.getText();

        if (!validateBookAndMember(bookId, memberId)) {
            return;
        }

        outputArea.setText(issueManager.issueBook(bookId, memberId));
    }

    @FXML
    private void returnBook() {
        String bookId = returnBookField.getText();
        String memberId = returnMemberField.getText();

        if (!validateBookAndMember(bookId, memberId)) {
            return;
        }

        outputArea.setText(issueManager.returnBook(bookId, memberId));
    }

    private boolean validateBookAndMember(String bookId, String memberId) {
        if (bookId == null || bookId.isBlank() || memberId == null || memberId.isBlank()) {
            outputArea.setText("Book ID and Member ID are required.");
            return false;
        }

        if (library.findBook(bookId.trim()) == null) {
            outputArea.setText("Book Not Found");
            return false;
        }

        if (library.findMember(memberId.trim()) == null) {
            outputArea.setText("Member Not Found");
            return false;
        }

        return true;
    }
}
