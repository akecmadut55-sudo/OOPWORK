package Package1;

public class BankAccount {
    private final String accountNumber;
    private final String accountHolderName;
    private double balance;
    protected boolean isActive;

    public BankAccount(String accountNumber, String accountHolderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialDeposit;
        this.isActive = False;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return !isActive;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    void deactivateAccount() {
        this.isActive = false;
        System.out.println("Account " + accountNumber + " has been deactivated");
    }

    void reactivateAccount() {
        this.isActive = true;
        System.out.println("Account " + accountNumber + " has been reactivated");
    }

    public void displayAccountInfo() {
        System.out.println("Account: " + accountNumber +
                " | Holder: " + accountHolderName +
                " | Balance: $" + balance);
    }
}