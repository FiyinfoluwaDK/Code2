import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    Account account = new Account("Fiyin", "1234", 1);


    @Test
    public void testThatAccountExists() {

        assertNotNull(account);
    }


    @Test
    public void testThatAccountNameIsFiyin() {

        assertEquals("Fiyin", account.getName());
    }


    @Test
    public void testThatAccountNumberIsOne() {

        assertEquals(1, account.getNumber());
    }


    @Test
    public void testThatNewAccountHasZeroBalance() {

        assertEquals(0, account.checkBalance("1234"));
    }


    @Test
    public void testThatDepositing1000IncreasesBalanceTo1000() {

        account.deposit(1000);

        assertEquals(1000, account.checkBalance("1234"));
    }


    @Test
    public void testThatDepositing1000And500IncreasesBalanceTo1500() {

        account.deposit(1000);
        account.deposit(500);

        assertEquals(1500, account.checkBalance("1234"));
    }


    @Test
    public void testThatDepositingNegativeAmountThrowsInvalidAmountException() {

        assertThrows(InvalidAmountException.class,
                () -> account.deposit(-500));

        assertEquals(0, account.checkBalance("1234"));
    }


    @Test
    public void testThatDepositingZeroThrowsInvalidAmountException() {

        assertThrows(InvalidAmountException.class,
                () -> account.deposit(0));
    }


    @Test
    public void testThatDepositing2000AndWithdrawing500Leaves1500() {

        account.deposit(2000);
        account.withdraw(500, "1234");

        assertEquals(1500, account.checkBalance("1234"));
    }


    @Test
    public void testThatWithdrawing2000FromZeroBalanceThrowsInsufficientFundsException() {

        assertThrows(InsufficientFundsException.class,
                () -> account.withdraw(2000, "1234"));

        assertEquals(0, account.checkBalance("1234"));
    }


    @Test
    public void testThatWithdrawingNegativeAmountDoesNotChangeBalance() {

        account.deposit(1000);

        assertThrows(InvalidAmountException.class,
                () -> account.withdraw(-500, "1234"));

        assertEquals(1000, account.checkBalance("1234"));
    }


    @Test
    public void testThatWithdrawingZeroThrowsInvalidAmountException() {

        assertThrows(InvalidAmountException.class,
                () -> account.withdraw(0, "1234"));
    }


    @Test
    public void testThatWithdrawingWithIncorrectPinDoesNotChangeBalance() {

        account.deposit(1000);

        assertThrows(InvalidPinException.class,
                () -> account.withdraw(500, "5678"));

        assertEquals(1000, account.checkBalance("1234"));
    }


    @Test
    public void testThatCheckingBalanceWithIncorrectPinThrowsInvalidPinException() {

        assertThrows(InvalidPinException.class,
                () -> account.checkBalance("5678"));
    }


    @Test
    public void testThatCreatingAccountWithThreeDigitPinThrowsInvalidPinException() {

        assertThrows(InvalidPinException.class,
                () -> new Account("John", "123", 2));
    }


    @Test
    public void testThatCreatingAccountWithFiveDigitPinThrowsInvalidPinException() {

        assertThrows(InvalidPinException.class,
                () -> new Account("John", "12345", 2));
    }


    @Test
    public void testThatCreatingAccountWithAlphabeticalPinThrowsInvalidPinException() {

        assertThrows(InvalidPinException.class,
                () -> new Account("John", "abcd", 2));
    }


    @Test
    public void testThatCreatingAccountWithPinStartingWithZeroIsValid() {

        Account secondAccount = new Account("John", "0123", 2);

        assertEquals(0, secondAccount.checkBalance("0123"));
    }


    
}