package ui;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import model.CentralLibrary;
import model.IssueManager;
import model.LibraryLogger;

import java.io.IOException;

public class LogsViewController implements LibraryContextAware {
    @FXML
    private TextArea logsArea;

    @Override
    public void setContext(CentralLibrary library, IssueManager issueManager) {
        reloadLogs();
    }

    @FXML
    private void reloadLogs() {
        try {
            logsArea.setText(String.join("\n", LibraryLogger.readLogs()));
        } catch (IOException e) {
            logsArea.setText("No logs found.");
        }
    }

    @FXML
    private void clearLogs() {
        try {
            LibraryLogger.clearLogs();
            logsArea.clear();
        } catch (IOException e) {
            logsArea.setText("Unable to clear logs.");
        }
    }
}
