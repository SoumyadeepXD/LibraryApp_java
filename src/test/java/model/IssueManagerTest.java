package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IssueManagerTest {
    @Test
    void issuesAndReturnsBooksAgainstInventory() {
        IssueManager issueManager = new IssueManager();
        issueManager.addInventory("101", 1);

        assertEquals("Book Issued Successfully!", issueManager.issueBook("101", "M001"));
        assertEquals("Book is already issued to this member.", issueManager.issueBook("101", "M001"));
        assertEquals("Book not available.", issueManager.issueBook("101", "M002"));
        assertEquals("Returned Successfully! Fine: ₹0.00", issueManager.returnBook("101", "M001"));
        assertEquals("Available: 1/1", issueManager.getInventoryStatus("101"));
    }
}
