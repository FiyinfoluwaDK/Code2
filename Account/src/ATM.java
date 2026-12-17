import java.util.Scanner;

public class ATM {

    private static Bank bank = new Bank("Game Bank");
    private static Scanner input = new Scanner(System.in);


    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            displayMenu();

            String choice = input.nextLine();

            try {

                switch (choice) {

                    case "1" -> registerCustomer();

                    case "2" -> deposit();

                    case "3" -> withdraw();

                    case "4" -> transfer();

                    case "5" -> checkBalance();

                    case "6" -> removeAccount();

                    case "7" -> {

                        System.out.println(
                                "Thank you for banking with us.");

                        running = false;
                    }

                    default -> System.out.println(
                            "Invalid selection.");
                }

            } catch (RuntimeException exception) {

                System.out.println(exception.getMessage());
            }
        }


    }


    private static void displayMenu() {

        System.out.println("""

                =============================
                         GAME BANK
                =============================
                1. Register Customer
                2. Deposit
                3. Withdraw
                4. Transfer
                5. Check Balance
                6. Remove Account
                7. Exit
                =============================
                """);

        System.out.print("Enter your choice: ");
    }


    private static void registerCustomer() {

        System.out.print("Enter first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter last name: ");
        String lastName = input.nextLine();

        System.out.print("Create a four-digit PIN: ");
        String pin = input.nextLine();

        Account account = bank.registerCustomer(
                firstName, lastName, pin);

        System.out.println("Account created successfully.");

        System.out.println("Account name: "
                + account.getName());

        System.out.println("Account number: "
                + account.getNumber());
    }


    private static void deposit() {

        System.out.print("Enter account number: ");
        int accountNumber = Integer.parseInt(input.nextLine());

        System.out.print("Enter deposit amount: ");
        int amount = Integer.parseInt(input.nextLine());

        bank.deposit(accountNumber, amount);

        System.out.println("Deposit successful.");
    }


    private static void withdraw() {

        System.out.print("Enter account number: ");
        int accountNumber = Integer.parseInt(input.nextLine());

        System.out.print("Enter withdrawal amount: ");
        int amount = Integer.parseInt(input.nextLine());

        System.out.print("Enter your PIN: ");
        String pin = input.nextLine();

        bank.withdraw(accountNumber, amount, pin);

        System.out.println("Withdrawal successful.");
    }


    private static void transfer() {

        System.out.print("Enter sender account number: ");
        int fromAccountNumber = Integer.parseInt(input.nextLine());

        System.out.print("Enter receiver account number: ");
        int toAccountNumber = Integer.parseInt(input.nextLine());

        System.out.print("Enter transfer amount: ");
        int amount = Integer.parseInt(input.nextLine());

        System.out.print("Enter your PIN: ");
        String pin = input.nextLine();

        bank.transfer(fromAccountNumber,
                toAccountNumber, amount, pin);

        System.out.println("Transfer successful.");
    }


    private static void checkBalance() {

        System.out.print("Enter account number: ");
        int accountNumber = Integer.parseInt(input.nextLine());

        System.out.print("Enter your PIN: ");
        String pin = input.nextLine();

        int balance = bank.checkBalance(accountNumber, pin);

        System.out.println("Current balance: " + balance);
    }


    private static void removeAccount() {

        System.out.print("Enter account number: ");
        int accountNumber = Integer.parseInt(input.nextLine());

        System.out.print("Enter your PIN: ");
        String pin = input.nextLine();

        bank.removeAccount(accountNumber, pin);

        System.out.println("Account removed successfully.");
    }
}