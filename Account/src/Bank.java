import java.util.ArrayList;
import java.util.List;

public class Bank {

    private String name;
    private List<Account> accounts;
    private int nextAccountNumber;


    public Bank(String name) {

        this.name = name;
        accounts = new ArrayList<>();
        nextAccountNumber = 1;
    }


    public String getName() {
        return name;
    }


    public int getNumberOfAccounts() {
        return accounts.size();
    }


    public Account registerCustomer(String firstName,
                                    String lastName,
                                    String pin) {

        String name = firstName + " " + lastName;

        Account account = new Account(
                name, pin, nextAccountNumber);

        accounts.add(account);

        nextAccountNumber++;

        return account;
    }


    public Account findAccount(int accountNumber) {

        for (Account account : accounts) {

            if (account.getNumber() == accountNumber) {
                return account;
            }
        }

        throw new IllegalArgumentException(
                "Account does not exist.");
    }


    public void deposit(int accountNumber, int amount) {

        Account account = findAccount(accountNumber);

        account.deposit(amount);
    }


    public void withdraw(int accountNumber,
                         int amount,
                         String pin) {

        Account account = findAccount(accountNumber);

        account.withdraw(amount, pin);
    }


    public int checkBalance(int accountNumber, String pin) {

        Account account = findAccount(accountNumber);

        return account.checkBalance(pin);
    }


    public void transfer(int fromAccountNumber,
                         int toAccountNumber,
                         int amount,
                         String pin) {

        if (fromAccountNumber == toAccountNumber) {
            throw new IllegalArgumentException(
                    "Cannot transfer to the same account.");
        }

        Account fromAccount = findAccount(fromAccountNumber);
        Account toAccount = findAccount(toAccountNumber);

        toAccount.validateDeposit(amount);

        fromAccount.withdraw(amount, pin);

        toAccount.deposit(amount);
    }


    public void removeAccount(int accountNumber, String pin) {

        Account account = findAccount(accountNumber);

        if (account.checkBalance(pin) != 0) {
            throw new IllegalStateException(
                    "Account balance must be zero before removal.");
        }

        accounts.remove(account);
    }
}