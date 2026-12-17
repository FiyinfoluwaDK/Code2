import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    Bank bank = new Bank("Game Bank");


    @Test
    public void testThatBankExists() {

        assertNotNull(bank);
    }


    @Test
    public void testThatBankNameIsGameBank() {

        assertEquals("Game Bank", bank.getName());
    }


    @Test
    public void testThatNewBankHasZeroAccounts() {

        assertEquals(0, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatRegisteringOneCustomerCreatesOneAccount() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");

        assertEquals(1, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatRegisteringTwoCustomersCreatesTwoAccounts() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");
        bank.registerCustomer("John", "Doe", "5678");

        assertEquals(2, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatRegisteringTwoCustomersCreatesDifferentAccountNumbers() {

        Account firstAccount =
                bank.registerCustomer("Fiyin", "Daniel", "1234");

        Account secondAccount =
                bank.registerCustomer("John", "Doe", "5678");

        assertNotEquals(firstAccount.getNumber(),
                secondAccount.getNumber());
    }


    @Test
    public void testThatAccountCanBeFoundUsingAccountNumber() {

        Account account =
                bank.registerCustomer("Fiyin", "Daniel", "1234");

        assertSame(account, bank.findAccount(1));
    }


    @Test
    public void testThatFindingNonexistentAccountThrowsException() {

        assertThrows(IllegalArgumentException.class,
                () -> bank.findAccount(10));
    }


    @Test
    public void testThatRegisteringCustomerWithInvalidPinDoesNotCreateAccount() {

        assertThrows(InvalidPinException.class,
                () -> bank.registerCustomer(
                        "Fiyin", "Daniel", "123"));

        assertEquals(0, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatDepositing1000IntoAccountOneIncreasesBalanceTo1000() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");

        bank.deposit(1, 1000);

        assertEquals(1000, bank.checkBalance(1, "1234"));
    }


    @Test
    public void testThatDepositing2000AndWithdrawing500Leaves1500() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");

        bank.deposit(1, 2000);
        bank.withdraw(1, 500, "1234");

        assertEquals(1500, bank.checkBalance(1, "1234"));
    }


    @Test
    public void testThatDepositingIntoOneAccountDoesNotAffectAnotherAccount() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");
        bank.registerCustomer("John", "Doe", "5678");

        bank.deposit(1, 1000);

        assertEquals(1000, bank.checkBalance(1, "1234"));
        assertEquals(0, bank.checkBalance(2, "5678"));
    }


    @Test
    public void testThatTransferring500FromAccountOneToAccountTwoUpdatesBothBalances() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");
        bank.registerCustomer("John", "Doe", "5678");

        bank.deposit(1, 1000);
        bank.transfer(1, 2, 500, "1234");

        assertEquals(500, bank.checkBalance(1, "1234"));
        assertEquals(500, bank.checkBalance(2, "5678"));
    }


    @Test
    public void testThatTransferringWithInsufficientFundsDoesNotChangeBalances() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");
        bank.registerCustomer("John", "Doe", "5678");

        bank.deposit(1, 500);

        assertThrows(InsufficientFundsException.class,
                () -> bank.transfer(1, 2, 1000, "1234"));

        assertEquals(500, bank.checkBalance(1, "1234"));
        assertEquals(0, bank.checkBalance(2, "5678"));
    }


    @Test
    public void testThatTransferringWithIncorrectPinDoesNotChangeBalances() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");
        bank.registerCustomer("John", "Doe", "5678");

        bank.deposit(1, 1000);

        assertThrows(InvalidPinException.class,
                () -> bank.transfer(1, 2, 500, "9999"));

        assertEquals(1000, bank.checkBalance(1, "1234"));
        assertEquals(0, bank.checkBalance(2, "5678"));
    }


    @Test
    public void testThatTransferringNegativeAmountDoesNotChangeBalances() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");
        bank.registerCustomer("John", "Doe", "5678");

        bank.deposit(1, 1000);

        assertThrows(InvalidAmountException.class,
                () -> bank.transfer(1, 2, -500, "1234"));

        assertEquals(1000, bank.checkBalance(1, "1234"));
        assertEquals(0, bank.checkBalance(2, "5678"));
    }


    @Test
    public void testThatTransferringToNonexistentAccountDoesNotChangeBalance() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");

        bank.deposit(1, 1000);

        assertThrows(IllegalArgumentException.class,
                () -> bank.transfer(1, 10, 500, "1234"));

        assertEquals(1000, bank.checkBalance(1, "1234"));
    }


    @Test
    public void testThatAccountCannotTransferMoneyToItself() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");

        bank.deposit(1, 1000);

        assertThrows(IllegalArgumentException.class,
                () -> bank.transfer(1, 1, 500, "1234"));

        assertEquals(1000, bank.checkBalance(1, "1234"));
    }



    @Test
    public void testThatRemovingOneAccountFromTwoAccountsLeavesOneAccount() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");
        bank.registerCustomer("John", "Doe", "5678");

        bank.removeAccount(1, "1234");

        assertEquals(1, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatRemovedAccountCannotBeFound() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");

        bank.removeAccount(1, "1234");

        assertThrows(IllegalArgumentException.class,
                () -> bank.findAccount(1));
    }


    @Test
    public void testThatRemovingAccountWithIncorrectPinDoesNotRemoveAccount() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");

        assertThrows(InvalidPinException.class,
                () -> bank.removeAccount(1, "9999"));

        assertEquals(1, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatAccountWithPositiveBalanceCannotBeRemoved() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");

        bank.deposit(1, 1000);

        assertThrows(IllegalStateException.class,
                () -> bank.removeAccount(1, "1234"));

        assertEquals(1000, bank.checkBalance(1, "1234"));
        assertEquals(1, bank.getNumberOfAccounts());
    }


    @Test
    public void testThatRegisteringCustomerAfterRemovingAccountDoesNotReuseAccountNumber() {

        bank.registerCustomer("Fiyin", "Daniel", "1234");
        bank.registerCustomer("John", "Doe", "5678");

        bank.removeAccount(1, "1234");

        Account thirdAccount =
                bank.registerCustomer("Peter", "Parker", "4321");

        assertEquals(3, thirdAccount.getNumber());
    }
}