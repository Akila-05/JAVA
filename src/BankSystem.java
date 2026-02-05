// BankSystem.java
import java.util.*;

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();

        // Create some accounts
        accounts.add(new SavingsAccount(1001, "Alice", 5000, 5));
        accounts.add(new CurrentAccount(2001, "Bob", 3000, 1000));

        while (true) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Account Type");
            System.out.println("5. Add Interest (Savings only)");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            if (choice == 6) break;

            System.out.print("Enter Account Number: ");
            int accNo = sc.nextInt();

            Account account = findAccount(accounts, accNo);
            if (account == null) {
                System.out.println("Account not found!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter withdraw amount: ");
                    double w = sc.nextDouble();
                    account.withdraw(w);
                    break;
                case 3:
                    System.out.println("Balance: " + account.getBalance());
                    break;
                case 4:
                    account.displayAccountType();  // Polymorphism
                    break;
                case 5:
                    if (account instanceof SavingsAccount) {
                        ((SavingsAccount) account).addInterest();
                    } else {
                        System.out.println("Interest only applies to Savings Accounts.");
                    }
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }
        sc.close();
    }

    // Utility method to find account
    public static Account findAccount(ArrayList<Account> accounts, int accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo) return acc;
        }
        return null;
    }
}
