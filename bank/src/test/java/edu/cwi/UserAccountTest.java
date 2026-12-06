package edu.cwi;

import java.util.Map;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class UserAccountTest {

    @Test
    public void testAccessorsAndFormattedBalance() {
        Map<String, String> transactions = Map.of("67", "DEPOSIT");
        UserAccount userAccount = new UserAccount(
                "42",
                "jdoe",
                "Jane Doe",
                AppRole.CUSTOMER,
                1234.5,
                transactions);

        assertEquals("42", userAccount.id());
        assertEquals("jdoe", userAccount.loginUsername());
        assertEquals("Jane Doe", userAccount.username());
        assertEquals(AppRole.CUSTOMER, userAccount.role());
        assertEquals(Double.valueOf(1234.5), userAccount.balance());
        assertEquals(transactions, userAccount.transactions());
        assertEquals("$1,234.50", userAccount.formatBalance());
    }
}
