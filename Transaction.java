package bankingsystem;

import java.sql.Date;

public class Transaction {
    private int transactionId;
    private int accountNumber;
    private String type; // deposit, withdrawal, transfer in/out
    private double amount;
    private Date date;

    public Transaction(int transactionId, int accountNumber, String type, double amount) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.date = new Date(System.currentTimeMillis());
    }

    public int getTransactionId() {
        return transactionId;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public Date getDate() {
        return date;
    }

    public String displayDetails() {
        return "TxnID: " + transactionId + ", Acc#: " + accountNumber + ", Type: " + type + ", Amount: " + amount + ", Date: " + date;
    }
}
