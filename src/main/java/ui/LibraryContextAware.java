package ui;

import model.CentralLibrary;
import model.IssueManager;

public interface LibraryContextAware {
    void setContext(CentralLibrary library, IssueManager issueManager);
}
