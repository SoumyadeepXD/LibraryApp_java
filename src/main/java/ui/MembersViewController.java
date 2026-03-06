package ui;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.CentralLibrary;
import model.IssueManager;
import model.LibraryMemberBase;

public class MembersViewController implements LibraryContextAware {
    @FXML
    private TextField memberIdField;

    @FXML
    private TextArea outputArea;

    private CentralLibrary library;

    @Override
    public void setContext(CentralLibrary library, IssueManager issueManager) {
        this.library = library;
    }

    @FXML
    private void searchMember() {
        String memberId = memberIdField.getText();
        if (memberId == null || memberId.isBlank()) {
            outputArea.setText("Enter a member ID.");
            return;
        }

        LibraryMemberBase member = library.findMember(memberId.trim());
        outputArea.setText(member == null ? "Member Not Found" : member.getMemberDetails());
    }
}
