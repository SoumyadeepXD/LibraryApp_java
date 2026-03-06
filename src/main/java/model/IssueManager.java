package model;

import java.util.*;

public class IssueManager {

    private final Map<String, Inventory> inventoryMap = new HashMap<>();
    private final List<Transaction> transactions = new ArrayList<>();

    public void addInventory(String bookId, int count) {
        inventoryMap.put(bookId, new Inventory(bookId, count));
    }

    public String issueBook(String bookId, String memberId) {
        if (bookId == null || bookId.isBlank() || memberId == null || memberId.isBlank()) {
            return "Book ID and Member ID are required.";
        }

        String trimmedBookId = bookId.trim();
        String trimmedMemberId = memberId.trim();

        if (hasOpenTransaction(trimmedBookId, trimmedMemberId)) {
            return "Book is already issued to this member.";
        }

        Inventory inv = inventoryMap.get(trimmedBookId);
        if (inv == null) return "No inventory found.";
        if (!inv.isAvailable()) return "Book not available.";

        inv.issueBook();
        Transaction t = new Transaction(trimmedBookId, trimmedMemberId);
        transactions.add(t);

        LibraryLogger.log("Issued: Book " + trimmedBookId + " to Member " + trimmedMemberId);
        return "Book Issued Successfully!";
    }

    public String returnBook(String bookId, String memberId) {
        if (bookId == null || bookId.isBlank() || memberId == null || memberId.isBlank()) {
            return "Book ID and Member ID are required.";
        }

        String trimmedBookId = bookId.trim();
        String trimmedMemberId = memberId.trim();

        for (Transaction t : transactions) {
            if (t.bookId.equals(trimmedBookId) && t.memberId.equals(trimmedMemberId) && t.returnDate == null) {
                t.close();
                double fine = FineCalculator.calculateFine(t);
                Inventory inv = inventoryMap.get(trimmedBookId);
                if (inv != null) inv.returnBook();

                LibraryLogger.log("Returned: Book " + trimmedBookId + " by Member " + trimmedMemberId + " Fine=" + fine);
                return String.format("Returned Successfully! Fine: ₹%.2f", fine);
            }
        }
        return "Transaction not found!";
    }

    public String getInventoryStatus(String bookId) {
        Inventory inv = inventoryMap.get(bookId);
        return inv == null ? "Not Found" : inv.getStatus();
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    private boolean hasOpenTransaction(String bookId, String memberId) {
        return transactions.stream().anyMatch(transaction ->
                transaction.bookId.equals(bookId)
                        && transaction.memberId.equals(memberId)
                        && transaction.returnDate == null);
    }
}
