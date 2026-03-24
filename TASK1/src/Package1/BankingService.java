package Package1;

public class BankingService {

    public void deposit(BankAccount account, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }

        Integer newBalance = account.getBalance() + amount;
        account.setBalance(newBalance);
        System.out.println("Deposited: $" + amount + " | New balance: $" + account.getBalance());
    }

    public void withdraw(BankAccount account, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
            return;
        }

        if (account.isActive()) {
            System.out.println("Account is inactive");
            return;
        }

        if (account.getBalance() >= amount) {
            double newBalance = account.getBalance() - amount;
            account.setBalance(newBalance);
            System.out.println("Withdrawn: $" + amount + " | New balance: $" + account.getBalance());
        } else {
            System.out.println("Insufficient funds");
        }
    }

    public void transfer(BankAccount fromAccount, BankAccount toAccount, double amount) {
        withdraw(fromAccount, amount);
        deposit(toAccount, amount);
        System.out.println("Transfer completed: $" + amount);
    }

    public void showAccountDetails(BankAccount account) {
        account.displayAccountInfo();
    }
}