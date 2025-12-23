package bankingsystem;

public class Account {
    private int accountNumber;
    private String customerName;
    private String mobileNumber;
    private double balance;

    public Account(int accountNumber, String customerName, String mobileNumber, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0)
            balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public String displayInfo() {
        return "Acc#: " + accountNumber + ", Name: " + customerName + ", Mobile: " + mobileNumber + ", Balance: " + balance;
    }
}
