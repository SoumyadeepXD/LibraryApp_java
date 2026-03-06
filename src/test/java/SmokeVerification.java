import model.CentralLibrary;
import model.FineCalculator;
import model.IssueManager;
import model.LibraryLogger;
import model.Transaction;

import java.time.LocalDate;

public class SmokeVerification {
    public static void main(String[] args) throws Exception {
        CentralLibrary library = new CentralLibrary();
        library.loadBooks();
        library.loadMembers();

        require(library.findBook("101") != null, "Missing book 101");
        require(library.findMember("M001") != null, "Missing member M001");

        IssueManager manager = new IssueManager();
        manager.addInventory("101", 1);
        require("Book Issued Successfully!".equals(manager.issueBook("101", "M001")), "Issue flow failed");
        require(
                "Book is already issued to this member.".equals(manager.issueBook("101", "M001")),
                "Duplicate issue flow failed"
        );
        require(
                "Returned Successfully! Fine: ₹0.00".equals(manager.returnBook("101", "M001")),
                "Return flow failed"
        );

        Transaction transaction = new Transaction("101", "M001", LocalDate.of(2026, 1, 1));
        transaction.returnDate = LocalDate.of(2026, 1, 18);
        require(FineCalculator.calculateFine(transaction) == 6.0, "Fine calculation failed");

        System.setProperty("library.log.path", "/tmp/library-smoke.log");
        LibraryLogger.clearLogs();
        LibraryLogger.log("smoke-entry");
        require(LibraryLogger.readLogs().size() == 1, "Log flow failed");
        System.clearProperty("library.log.path");

        require(ClassLoader.getSystemResource("ui/dashboard.fxml") != null, "dashboard.fxml missing");
        require(ClassLoader.getSystemResource("ui/books.fxml") != null, "books.fxml missing");
        require(ClassLoader.getSystemResource("ui/style.css") != null, "style.css missing");

        System.out.println("manual smoke passed");
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException(message);
        }
    }
}
