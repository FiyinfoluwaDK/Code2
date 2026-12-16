import java.util.ArrayList;

public class Bank {

    private final String bankName;
    private final ArrayList<Account> accounts;
    private int nextAccountNumber;


    public Bank(String bankName) {

        this.bankName = bankName;
        accounts = new ArrayList<>();
        nextAccountNumber = 1;
    }


    public String getBankName() {
        return bankName;
    }


    public int getNumberOfAccounts() {
        return accounts.size();
    }


    public Account createAccount(String accountName, int pin) {

        Account account = new Account(
                nextAccountNumber, accountName, pin);

        accounts.add(account);
        nextAccountNumber++;

        return account;
    }


    public Account findAccount(int accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        throw new IllegalArgumentException("Account does not exist.");
    }


    public void deposit(int accountNumber, int amount) {

        Account account = findAccount(accountNumber);

        account.deposit(amount);
    }


    public void withdraw(int accountNumber, int amount, int pin) {

        Account account = findAccount(accountNumber);

        account.withdraw(amount, pin);
    }


    public int checkBalance(int accountNumber, int pin) {

        Account account = findAccount(accountNumber);

        return account.checkBalance(pin);
    }


    public void transfer(int fromAccountNumber,
                         int toAccountNumber,
                         int amount,
                         int pin) {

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


    public void changePin(int accountNumber, int oldPin, int newPin) {

        Account account = findAccount(accountNumber);

        account.changePin(oldPin, newPin);
    }
}
