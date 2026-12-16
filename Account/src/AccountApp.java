public class AccountApp {

    public static void main(String[] args) {

        Bank bank = new Bank("Game Bank");

        Account firstAccount = bank.createAccount("Fiyin", 1234);
        Account secondAccount = bank.createAccount("David", 5678);

        int firstAccountNumber = firstAccount.getAccountNumber();
        int secondAccountNumber = secondAccount.getAccountNumber();

        bank.deposit(firstAccountNumber, 1000);
        bank.deposit(secondAccountNumber, 500);

        bank.withdraw(firstAccountNumber, 200, 1234);

        bank.transfer(firstAccountNumber,
                secondAccountNumber, 300, 1234);

        System.out.println("Bank: " + bank.getBankName());

        System.out.println("Number of accounts: "
                + bank.getNumberOfAccounts());

        System.out.println(firstAccount.getAccountName()
                + "'s balance: "
                + bank.checkBalance(firstAccountNumber, 1234));

        System.out.println(secondAccount.getAccountName()
                + "'s balance: "
                + bank.checkBalance(secondAccountNumber, 5678));
    }
}