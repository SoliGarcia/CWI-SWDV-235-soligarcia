package edu.cwi;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class TransactionTest {

    @Test
    public void testSettersAndGetters() {
        Transaction transaction = new Transaction();
        BigDecimal amount = new BigDecimal("125.50");
        LocalDateTime createdAt = LocalDateTime.of(2026, 12, 5, 20, 48);

        transaction.setTransactionId(67);
        transaction.setAccountId(42);
        transaction.setTransactionType("DEPOSIT");
        transaction.setAmount(amount);
        transaction.setDescription("Weekly deposit");
        transaction.setCreatedAt(createdAt);

        assertEquals(67, transaction.getTransactionId());
        assertEquals(42, transaction.getAccountId());
        assertEquals("DEPOSIT", transaction.getTransactionType());
        assertEquals(amount, transaction.getAmount());
        assertEquals("Weekly deposit", transaction.getDescription());
        assertEquals(createdAt, transaction.getCreatedAt());
    }
}