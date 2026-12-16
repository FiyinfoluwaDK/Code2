public class Account {

    private final int accountNumber;
    private final String accountName;
    private int balance;
    private int pin;

    public Account(int accountNumber, String accountName, int pin) {

        validatePin(pin);

        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.pin = pin;
        this.balance = 0;
    }


    public int getAccountNumber() {
        return accountNumber;
    }


    public String getAccountName() {
        return accountName;
    }


    public int checkBalance(int pin) {
        authenticatePin(pin);
        return balance;
    }


    public void deposit(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be greater than zero.");
        }

        balance += amount;
    }


    public void withdraw(int amount, int pin) {

        authenticatePin(pin);

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new IllegalArgumentException(
                    "Insufficient funds.");
        }

        balance -= amount;
    }


    public void changePin(int oldPin, int newPin) {

        authenticatePin(oldPin);
        validatePin(newPin);

        pin = newPin;
    }


    private void validatePin(int pin) {

        if (pin < 1000 || pin > 9999) {
            throw new IllegalArgumentException(
                    "PIN must be a four-digit number.");
        }
    }


    private void authenticatePin(int pin) {

        if (this.pin != pin) {
            throw new IllegalArgumentException(
                    "Incorrect PIN.");
        }
    }


    void validateDeposit(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be greater than zero.");
        }

    }
}