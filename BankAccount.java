
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;
    private List<String> transactions = new ArrayList<>();

    
    public static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    
    public BankAccount(String accountNumber, String holderName, double balance) {
        if (balance < 0) throw new IllegalArgumentException("Initial balance cannot be negative.");
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        transactions.add("Account created with balance amount: " + balance);
    }

    
    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        balance += amount;
        transactions.add("Deposited: " + amount);
    }

    
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        if (amount > balance) throw new InsufficientFundsException("Not enough funds.");
        balance -= amount;
        transactions.add("Withdrew: " + amount);
    }

    
    public void addInterest(double rate) {
        if (rate < 0) throw new IllegalArgumentException("Rate must be positive.");
        double interest = balance * rate / 100;
        balance += interest;
        transactions.add("Interest added: " + interest);
    }
    public double getBalance() {
        return balance;
    }

    
    public String getHolderName() {
        return holderName;
    }

    
    public String getAccountNumber() {
        return accountNumber;
    }


    public List<String> getTransactions() {
        return transactions;
    }

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create account
        System.out.print("Enter the Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter the Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance of account holder: ");
        double bal = sc.nextDouble();

        BankAccount account = new BankAccount(accNo, name, bal);

        int choice;
        do {
            System.out.println("\n****** Bank Account Menu *****");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Add Interest");
            System.out.println("4. View Balance");
            System.out.println("5. View Transactions");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        double dep = sc.nextDouble();
                        account.deposit(dep);
                        System.out.println("Deposited successfully!");
                        break;
                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        double wd = sc.nextDouble();
                        account.withdraw(wd);
                        System.out.println("Withdrawn successfully!");
                        break;
                    case 3:
                        System.out.print("Enter interest rate (%): ");
                        double rate = sc.nextDouble();
                        account.addInterest(rate);
                        System.out.println("Interest added successfully!");
                        break;
                    case 4:
                        System.out.println("Account Holder: " + account.getHolderName());
                        System.out.println("Account Number: " + account.getAccountNumber());
                        System.out.println("Current Balance: " + account.getBalance());
                        break;
                    case 5:
                        System.out.println("Transaction History:");
                        for (String t : account.getTransactions()) {
                            System.out.println(" - " + t);
                        }
                        break;
                    case 6:
                        System.out.println("Exiting... Thank you!");
                        break;
                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 6);

        sc.close();
    }
}
