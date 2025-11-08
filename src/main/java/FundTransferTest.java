
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FundTransferTest {

    @Test
    void testSuccessfulTransfer() {
        Account sender = new Account("Saketh", "ACC1001", 50000);
        Account receiver = new Account("Keerthika", "ACC1002", 10000);

        double amount = 20000;

        assertTrue(sender.hasSufficientFunds(amount), "Sender should have sufficient balance");

        // Simulate transfer
        Account newSender = sender.updateBalance(sender.balance() - amount);
        Account newReceiver = receiver.updateBalance(receiver.balance() + amount);

        // Validate new balances
        assertEquals(30000, newSender.balance(), 0.001);
        assertEquals(30000, newReceiver.balance(), 0.001);
    }

    @Test
    void testTransferFailsDueToInsufficientFunds() {
        Account sender = new Account("Bhavana", "ACC1003", 5000);
        Account receiver = new Account("Arjun", "ACC1004", 8000);

        double amount = 4500;

        // Sender should not have enough funds since min balance must be ₹1000
        assertFalse(sender.hasSufficientFunds(amount), "Sender should NOT have sufficient funds");

        // Verify balances remain unchanged
        assertEquals(5000, sender.balance(), 0.001);
        assertEquals(8000, receiver.balance(), 0.001);
    }

    @Test
    void testMinimumBalanceRule() {
        Account sender = new Account("Ridhima", "ACC1005", 1200);
        double amount = 300;

        // After deduction, balance would be 900 — below min balance
        assertFalse(sender.hasSufficientFunds(amount), "Transfer should fail due to minimum balance rule");
    }

    @Test
    void testUpdateBalanceCreatesNewRecord() {
        Account acc = new Account("Keerthika", "ACC2001", 10000);
        Account updatedAcc = acc.updateBalance(15000);

        // Check immutability
        assertNotSame(acc, updatedAcc, "Record should be immutable — new object returned");
        assertEquals(15000, updatedAcc.balance());
        assertEquals(10000, acc.balance()); // old record unchanged
    }

    @Test
    void testStaticMethodBankPolicy() {
        // Just ensures method runs without exception
        assertDoesNotThrow(Account::showBankPolicy, "Bank policy display should execute without error");
    }
}
