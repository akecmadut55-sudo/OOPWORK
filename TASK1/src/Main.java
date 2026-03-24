import Package1.BankingService;
import Package1.BankAccount;
import Package1.AccountOperations;


public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("ACC001", "William", 1000.00);
        BankAccount account2 = new BankAccount("ACC002", "Santino", 500.00);

        BankingService service = new BankingService(); Akech Madut

        System.out.println("INITIAL ACCOUNT DETAILS");
        service.showAccountDetails(account1);
        service.showAccountDetails(account2);

        System.out.println("PERFORMING OPERATIONS");
        service.deposit(account1, 500.00);
        service.withdraw(account2, 100.00);
        service.transfer(account1, account2, 200.00);

        System.out.println("FINAL ACCOUNT DETAILS");
        service.showAccountDetails(account1);
        service.showAccountDetails(account2);
        System.out.println("ACCESS CONTROL DEMONSTRATION");
        System.out.println("✓ Public methods (deposit, withdraw) are accessible");
        System.out.println("✓ Protected methods (setBalance) accessible within package");
        System.out.println("✗ Package-private methods (deactivateAccount) not accessible outside account package");
        System.out.println("✗ Private fields (balance) not directly accessible");
    }
}