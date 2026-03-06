package model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FineCalculatorTest {
    @Test
    void returnsZeroFineWithinBorrowWindow() {
        Transaction transaction = new Transaction("101", "M001", LocalDate.of(2026, 1, 1));
        transaction.returnDate = LocalDate.of(2026, 1, 10);

        assertEquals(0.0, FineCalculator.calculateFine(transaction));
    }

    @Test
    void chargesTwoUnitsPerDayAfterBorrowWindow() {
        Transaction transaction = new Transaction("101", "M001", LocalDate.of(2026, 1, 1));
        transaction.returnDate = LocalDate.of(2026, 1, 18);

        assertEquals(6.0, FineCalculator.calculateFine(transaction));
    }
}
