package LAB4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @description:  BankTest.java
 * @author:       Lê Phạm Gia Long - 24657011
 * @version:      1.0
 * @created:      28 thg 9, 2025 17:32:16
 */

public class BankTest {
    @Test
    public void testBankConstructorsAndAddFind() {
        Bank bank = new Bank("TestBank", 3);
        bank.addNew("B001", "Ann", 10.0);
        bank.addNew("B002", "Ben", 20.0);
        assertEquals(2, bank.getNumberOfAccounts());
        assertNotNull(bank.find("B001"));
        assertNull(bank.find("X999"));
    }

    @Test
    public void testAddDuplicateOrFull() {
        Bank bank = new Bank("Small", 2);
        bank.addNew("S1", "A", 0);
        bank.addNew("S2", "B", 0);
        assertThrows(IllegalArgumentException.class, () -> bank.addNew("S3", "C", 0));
        assertThrows(IllegalArgumentException.class, () -> bank.addNew("S1", "D", 0));
    }

    @Test
    public void testTotalBalance() {
        Bank bank = new Bank("Tot", 5);
        bank.addNew("T1", "X", 10);
        bank.addNew("T2", "Y", 20);
        assertEquals(30.0, bank.getTotalBalance());
    }

    @Test
    public void testInvalidBankArgs() {
        assertThrows(IllegalArgumentException.class, () -> new Bank("", 10));
        assertThrows(IllegalArgumentException.class, () -> new Bank("N", 0));
    }
}

