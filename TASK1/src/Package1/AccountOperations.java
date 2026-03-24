package Package1;


public class AccountOperations {

    static boolean validateTransaction(BankAccount account, double amount) {
        if (account.isActive()) {
            System.out.println("Error: Account is inactive");
            return false;
        }
        if (amount <= 0) {
            System.out.println("Error: Invalid amount");
            return false;
        }
        if (account.getBalance() < amount) {
            System.out.println("Error: Insufficient funds");
            return false;
        }
        return true;
    }

    static void processInterest(BankAccount account, double interestRate) {
        double interest = account.getBalance() * (interestRate / 100);
        double newBalance = account.getBalance() + interest;
        account.setBalance(newBalance);
        System.out.println("Interest added: $" + interest);
    }

    protected static void internalAudit(BankAccount account) {
        System.out.println("AUDIT: Account " + account.getAccountNumber() +
                " balance: $" + account.getBalance());
    }
}