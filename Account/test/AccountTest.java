import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    Account account = new Account(1, "Fiyin", 1234);


    @Test
    public void testThatAccountExists() {

        assertNotNull(account);
    }


    @Test
    public void testThatAccountNumberIsOne() {

        assertEquals(1, account.getAccountNumber());
    }


    @Test
    public void testThatAccountNameIsFiyin() {

        assertEquals("Fiyin", account.getAccountName());
    }


    @Test
    public void testThatNewAccountHasZeroBalance() {

        assertEquals(0, account.checkBalance(1234));
    }


    @Test
    public void testThatBalanceIncreasesWhenDepositing1000() {

        account.deposit(1000);

        assertEquals(1000, account.checkBalance(1234));
    }


    @Test
    public void testThatDepositing1000And500Returns1500() {

        account.deposit(1000);
        account.deposit(500);

        assertEquals(1500, account.checkBalance(1234));
    }


    @Test
    public void testThatDepositingNegativeAmountThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(-500));

        assertEquals(0, account.checkBalance(1234));
    }


    @Test
    public void testThatDepositingZeroThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(0));
    }


    @Test
    public void testThatDepositing2000AndWithdrawing500Leaves1500() {

        account.deposit(2000);
        account.withdraw(500, 1234);

        assertEquals(1500, account.checkBalance(1234));
    }


    @Test
    public void testThatWithdrawing2000FromZeroBalanceThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(2000, 1234));

        assertEquals(0, account.checkBalance(1234));
    }


    @Test
    public void testThatWithdrawingNegativeAmountDoesNotChangeBalance() {

        account.deposit(1000);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(-500, 1234));

        assertEquals(1000, account.checkBalance(1234));
    }


    @Test
    public void testThatWithdrawingZeroThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(0, 1234));
    }


    @Test
    public void testThatWithdrawingWithIncorrectPinDoesNotChangeBalance() {

        account.deposit(1000);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(500, 5678));

        assertEquals(1000, account.checkBalance(1234));
    }


    @Test
    public void testThatCheckingBalanceWithIncorrectPinThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> account.checkBalance(5678));
    }


    @Test
    public void testThatCreatingAccountWithNegativePinThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> new Account(2, "John", -1234));
    }


    @Test
    public void testThatCreatingAccountWithThreeDigitPinThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> new Account(2, "John", 123));
    }


    @Test
    public void testThatCreatingAccountWithFiveDigitPinThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> new Account(2, "John", 12345));
    }


    @Test
    public void testThatPinCanBeChangedFrom1234To5678() {

        account.changePin(1234, 5678);

        assertEquals(0, account.checkBalance(5678));
    }


    @Test
    public void testThatOldPinCannotBeUsedAfterChangingPin() {

        account.changePin(1234, 5678);

        assertThrows(IllegalArgumentException.class,
                () -> account.checkBalance(1234));
    }


    @Test
    public void testThatPinCannotBeChangedWithIncorrectOldPin() {

        assertThrows(IllegalArgumentException.class,
                () -> account.changePin(9999, 5678));

        assertEquals(0, account.checkBalance(1234));
    }


    @Test
    public void testThatPinCannotBeChangedToAnInvalidPin() {

        assertThrows(IllegalArgumentException.class,
                () -> account.changePin(1234, 123));

        assertEquals(0, account.checkBalance(1234));
    }
}