public class Account {

    private String name;
    private int balance;
    private String pin;
    private int number;


    public Account(String name, String pin, int number) {

        validatePin(pin);

        this.name = name;
        this.pin = pin;
        this.number = number;
        this.balance = 0;
    }


    public String getName() {
        return name;
    }


    public int getNumber() {
        return number;
    }


    public void deposit(int amount) {

        validateDeposit(amount);

        balance += amount;
    }


    public void withdraw(int amount, String pin) {

        authenticatePin(pin);

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient funds.");
        }

        balance -= amount;
    }


    public int checkBalance(String pin) {

        authenticatePin(pin);

        return balance;
    }


    private void validatePin(String pin) {

        if (pin == null || pin.length() != 4) {
            throw new InvalidPinException(
                    "PIN must contain four digits.");
        }

        for (int counter = 0; counter < pin.length(); counter++) {

            char digit = pin.charAt(counter);

            if (digit < '0' || digit > '9') {
                throw new InvalidPinException(
                        "PIN must contain only digits.");
            }
        }
    }


    private void authenticatePin(String pin) {

        if (!this.pin.equals(pin)) {
            throw new InvalidPinException("Incorrect PIN.");
        }
    }


    void validateDeposit(int amount) {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Deposit amount must be greater than zero.");
        }

    }
}