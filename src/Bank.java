import java.util.HashMap;

public class Bank {

    private HashMap<Integer, Account> accounts = new HashMap<>();

    // Create Account
    public void createAccount(int accountNumber, String holderName, double balance) {

        if (accounts.containsKey(accountNumber)) {
            System.out.println("Account already exists!");
            return;
        }

        Account account = new Account(accountNumber, holderName, balance);
        accounts.put(accountNumber, account);

        System.out.println("Account created successfully!");
    }

    // View All Accounts
    public void viewAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        for (Account account : accounts.values()) {
            account.display();
        }
    }

    // Search Account
    public void searchAccount(int accountNumber) {

        Account account = accounts.get(accountNumber);

        if (account != null) {
            account.display();
        } else {
            System.out.println("Account not found.");
        }
    }

    // Deposit
    public void depositMoney(int accountNumber, double amount) {

        Account account = accounts.get(accountNumber);

        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    // Withdraw
    public void withdrawMoney(int accountNumber, double amount) {

        Account account = accounts.get(accountNumber);

        if (account != null) {
            account.withdraw(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    // Check Balance
    public void checkBalance(int accountNumber) {

        Account account = accounts.get(accountNumber);

        if (account != null) {
            System.out.println("Current Balance : ₹" + account.getBalance());
        } else {
            System.out.println("Account not found.");
        }
    }

    // Delete Account
    public void deleteAccount(int accountNumber) {

        if (accounts.remove(accountNumber) != null) {
            System.out.println("Account deleted successfully!");
        } else {
            System.out.println("Account not found.");
        }
    }
}