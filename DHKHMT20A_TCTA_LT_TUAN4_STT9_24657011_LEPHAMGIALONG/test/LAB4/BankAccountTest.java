package LAB4;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @description:  BankAccountTest.java
 * @author:       Lê Phạm Gia Long - 24657011
 * @version:      1.0
 * @created:      28 thg 9, 2025 16:15:53
 */

public class BankAccountTest {

    @Test
    public void testDefaultConstructor() {
        BankAccount a = new BankAccount();
        assertEquals("0000-0000-0000", a.getAccountNumber());
        assertEquals("No name", a.getOwnerName());
        assertEquals(0.0, a.getBalance());
    }

    @Test
    public void testFullConstructorAndToString() {
        BankAccount a = new BankAccount("A001", "Alice", 100.0);
        assertEquals("A001", a.getAccountNumber());
        assertEquals("Alice", a.getOwnerName());
        assertEquals(100.0, a.getBalance());
        assertTrue(a.toString().contains("A001"));
    }

    @Test
    public void testDepositWithdraw() {
        BankAccount a = new BankAccount("A002", "Bob", 50.0);
        a.deposit(25.0);
        assertEquals(75.0, a.getBalance());
        a.withdraw(30.0);
        assertEquals(45.0, a.getBalance());
    }

    @Test
    public void testDepositInvalid() {
        BankAccount a = new BankAccount();
        assertThrows(IllegalArgumentException.class, () -> a.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> a.deposit(-5));
    }

    @Test
    public void testWithdrawInvalid() {
        BankAccount a = new BankAccount("A004", "Carol", 20.0);
        assertThrows(IllegalArgumentException.class, () -> a.withdraw(0));
        assertThrows(IllegalArgumentException.class, () -> a.withdraw(25.0));
    }

    @Test
    public void testTransfer() {
        BankAccount a = new BankAccount("A005", "Dan", 100.0);
        BankAccount b = new BankAccount("A006", "Eve", 10.0);
        a.transfer(b, 40.0);
        assertEquals(60.0, a.getBalance());
        assertEquals(50.0, b.getBalance());
    }

    @Test
    public void testSettersValidation() {
        BankAccount a = new BankAccount();
        assertThrows(IllegalArgumentException.class, () -> a.setAccountNumber(null));
        assertThrows(IllegalArgumentException.class, () -> a.setOwnerName(""));
    }
}

