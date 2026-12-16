import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    Bank bank = new Bank("First Bank");


    @Test
    public void testThatBankExists() {

        assertNotNull(bank);
    }


    @Test
    public void testThatBankNameIsFirstBank() {

        assertEquals("First Bank", bank.getBankName());
    }


    @Test
    public void testThatNewBankHasZeroAccounts() {

        assertEquals(0, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatBankHasOneAccountAfterCreatingOneAccount() {

        bank.createAccount("Fiyin", 1234);

        assertEquals(1, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatBankHasTwoAccountsAfterCreatingTwoAccounts() {

        bank.createAccount("Fiyin", 1234);
        bank.createAccount("John", 5678);

        assertEquals(2, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatTwoAccountsHaveDifferentAccountNumbers() {

        Account firstAccount = bank.createAccount("Fiyin", 1234);
        Account secondAccount = bank.createAccount("John", 5678);

        assertNotEquals(firstAccount.getAccountNumber(),
                secondAccount.getAccountNumber());
    }


    @Test
    public void testThatAccountCanBeFoundUsingAccountNumber() {

        Account account = bank.createAccount("Fiyin", 1234);

        assertSame(account,
                bank.findAccount(account.getAccountNumber()));
    }


    @Test
    public void testThatFindingNonexistentAccountThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> bank.findAccount(100));
    }


    @Test
    public void testThatCreatingAccountWithInvalidPinDoesNotAddAccount() {

        assertThrows(IllegalArgumentException.class,
                () -> bank.createAccount("Fiyin", 123));

        assertEquals(0, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatBankCanDeposit1000IntoAccount() {

        bank.createAccount("Fiyin", 1234);
        bank.deposit(1, 1000);

        assertEquals(1000, bank.checkBalance(1, 1234));
    }


    @Test
    public void testThatBankCanWithdraw500FromAnAccountWith1000() {

        bank.createAccount("Fiyin", 1234);

        bank.deposit(1, 1000);
        bank.withdraw(1, 500, 1234);

        assertEquals(500, bank.checkBalance(1, 1234));
    }


    @Test
    public void testThatDepositingIntoOneAccountDoesNotAffectAnotherAccount() {

        bank.createAccount("Fiyin", 1234);
        bank.createAccount("John", 5678);

        bank.deposit(1, 1000);

        assertEquals(1000, bank.checkBalance(1, 1234));
        assertEquals(0, bank.checkBalance(2, 5678));
    }


    @Test
    public void testThatTransferring300From1000Leaves700And300() {

        bank.createAccount("Fiyin", 1234);
        bank.createAccount("John", 5678);

        bank.deposit(1, 1000);
        bank.transfer(1, 2, 300, 1234);

        assertEquals(700, bank.checkBalance(1, 1234));
        assertEquals(300, bank.checkBalance(2, 5678));
    }


    @Test
    public void testThatTransferWithInsufficientFundsDoesNotChangeBalances() {

        bank.createAccount("Fiyin", 1234);
        bank.createAccount("John", 5678);

        bank.deposit(1, 500);

        assertThrows(IllegalArgumentException.class,
                () -> bank.transfer(1, 2, 1000, 1234));

        assertEquals(500, bank.checkBalance(1, 1234));
        assertEquals(0, bank.checkBalance(2, 5678));
    }


    @Test
    public void testThatTransferWithIncorrectPinDoesNotChangeBalances() {

        bank.createAccount("Fiyin", 1234);
        bank.createAccount("John", 5678);

        bank.deposit(1, 1000);

        assertThrows(IllegalArgumentException.class,
                () -> bank.transfer(1, 2, 500, 9999));

        assertEquals(1000, bank.checkBalance(1, 1234));
        assertEquals(0, bank.checkBalance(2, 5678));
    }


    @Test
    public void testThatTransferToNonexistentAccountDoesNotChangeBalance() {

        bank.createAccount("Fiyin", 1234);
        bank.deposit(1, 1000);

        assertThrows(IllegalArgumentException.class,
                () -> bank.transfer(1, 100, 500, 1234));

        assertEquals(1000, bank.checkBalance(1, 1234));
    }


    @Test
    public void testThatTransferringNegativeAmountDoesNotChangeBalances() {

        bank.createAccount("Fiyin", 1234);
        bank.createAccount("John", 5678);

        bank.deposit(1, 1000);

        assertThrows(IllegalArgumentException.class,
                () -> bank.transfer(1, 2, -500, 1234));

        assertEquals(1000, bank.checkBalance(1, 1234));
        assertEquals(0, bank.checkBalance(2, 5678));
    }


    @Test
    public void testThatAccountCannotTransferMoneyToItself() {

        bank.createAccount("Fiyin", 1234);
        bank.deposit(1, 1000);

        assertThrows(IllegalArgumentException.class,
                () -> bank.transfer(1, 1, 500, 1234));

        assertEquals(1000, bank.checkBalance(1, 1234));
    }


    @Test
    public void testThatBankCanChangeAccountPinFrom1234To5678() {

        bank.createAccount("Fiyin", 1234);

        bank.changePin(1, 1234, 5678);

        assertEquals(0, bank.checkBalance(1, 5678));
    }
}