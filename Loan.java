package bankingsystem;

public class Loan {
    private int loanId;
    private int accountNumber;
    private double amount;
    private String loanType;
    private double interestRate; // Annual interest rate in percent

    public Loan(int loanId, int accountNumber, double amount, String loanType, double interestRate) {
        this.loanId = loanId;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.loanType = loanType;
        this.interestRate = interestRate;
    }

    public int getLoanId() {
        return loanId;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public String getLoanType() {
        return loanType;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double calculateInstallment() {
        
        double monthlyInterestRate = interestRate / 12 / 100;
        int months = 12;
        if (monthlyInterestRate == 0) {
            return amount / months;
        }
        double installment = (amount * monthlyInterestRate) / (1 - Math.pow(1 + monthlyInterestRate, -months));
        return Math.round(installment * 100.0) / 100.0; 
    }

    @Override
    public String toString() {
        return "Loan ID: " + loanId +
                ", Account: " + accountNumber +
                ", Amount: " + amount +
                ", Type: " + loanType +
                ", Interest: " + interestRate +
                "%, Monthly Installment: " + calculateInstallment();
    }
}
