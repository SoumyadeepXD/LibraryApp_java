package model;

import java.time.LocalDate;

public class Transaction {
    public String bookId;
    public String memberId;
    public LocalDate issueDate;
    public LocalDate returnDate;

    public Transaction(String bookId, String memberId) {
        this(bookId, memberId, LocalDate.now());
    }

    public Transaction(String bookId, String memberId, LocalDate issueDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.returnDate = null;
    }

    public void close() {
        this.returnDate = LocalDate.now();
    }

    public boolean isOpen() {
        return returnDate == null;
    }
}
