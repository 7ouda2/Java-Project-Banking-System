package bankingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MainGUI {
    private final JFrame frame;
    private final JTextField txtAccNum;
    private final JTextField txtCustName;
    private final JTextField txtMobile;
    private final JTextField txtAmount;
    private final JTextField txtTargetAcc;
    private final JButton btnCreate;
    private final JButton btnDeposit;
    private final JButton btnWithdraw;
    private final JButton btnViewAccounts;
    private final JButton btnApplyLoan;
    private final JButton btnTransfer;
    private final JButton btnFilter;
    private final JTextArea txtArea;

    public MainGUI() {
        frame = new JFrame("MSA Banking System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLayout(new FlowLayout());

        frame.add(new JLabel("Account Number:"));
        txtAccNum = new JTextField(10);
        frame.add(txtAccNum);

        frame.add(new JLabel("Customer Name:"));
        txtCustName = new JTextField(15);
        frame.add(txtCustName);

        frame.add(new JLabel("Mobile Number:"));
        txtMobile = new JTextField(10);
        frame.add(txtMobile);

        btnCreate = new JButton("Create Account");
        frame.add(btnCreate);

        frame.add(new JLabel("Amount:"));
        txtAmount = new JTextField(10);
        frame.add(txtAmount);

        btnDeposit = new JButton("Deposit");
        frame.add(btnDeposit);

        btnWithdraw = new JButton("Withdraw");
        frame.add(btnWithdraw);

        frame.add(new JLabel("Target Account (for Transfer):"));
        txtTargetAcc = new JTextField(10);
        frame.add(txtTargetAcc);

        btnTransfer = new JButton("Transfer");
        frame.add(btnTransfer);

        btnApplyLoan = new JButton("Apply for Loan");
        frame.add(btnApplyLoan);

        btnViewAccounts = new JButton("View Accounts");
        frame.add(btnViewAccounts);

        btnFilter = new JButton("Filter Accounts");
        frame.add(btnFilter);

        txtArea = new JTextArea(20, 50);
        txtArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtArea);
        frame.add(scroll);

        btnCreate.addActionListener(e -> createAccount());
        btnDeposit.addActionListener(e -> deposit());
        btnWithdraw.addActionListener(e -> withdraw());
        btnViewAccounts.addActionListener(e -> viewAccounts());
        btnApplyLoan.addActionListener(e -> applyLoan());
        btnTransfer.addActionListener(e -> transfer());

        // Open the separate filter window
        btnFilter.addActionListener(e -> new FilterGui());

        frame.setVisible(true);
    }

    private void createAccount() {
        try {
            int accNum = Integer.parseInt(txtAccNum.getText());
            String name = txtCustName.getText();
            String mobile = txtMobile.getText();

            if (!Validation.isValidName(name)) {
                JOptionPane.showMessageDialog(frame, "Invalid name!");
                return;
            }
            if (!Validation.isValidMobile(mobile)) {
                JOptionPane.showMessageDialog(frame, "Invalid mobile number!");
                return;
            }

            Account acc = new Account(accNum, name, mobile, 0);
            boolean saved = DatabaseHandler.saveAccount(acc);

            if (saved) {
                JOptionPane.showMessageDialog(frame, "Account created!");
            } else {
                JOptionPane.showMessageDialog(frame, "Account already exists or error.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid account number!");
        }
    }

    private void deposit() {
        try {
            int accNum = Integer.parseInt(txtAccNum.getText());
            double amount = Double.parseDouble(txtAmount.getText());

            if (amount <= 0) {
                JOptionPane.showMessageDialog(frame, "Amount must be positive.");
                return;
            }

            Account acc = DatabaseHandler.getAccount(accNum);
            if (acc == null) {
                JOptionPane.showMessageDialog(frame, "Account not found.");
                return;
            }

            acc.deposit(amount);
            DatabaseHandler.updateAccount(acc);
            DatabaseHandler.saveTransaction(new Transaction(0, accNum, "Deposit", amount));

            JOptionPane.showMessageDialog(frame, "Deposit successful!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input!");
        }
    }

    private void withdraw() {
        try {
            int accNum = Integer.parseInt(txtAccNum.getText());
            double amount = Double.parseDouble(txtAmount.getText());

            if (amount <= 0) {
                JOptionPane.showMessageDialog(frame, "Amount must be positive.");
                return;
            }

            Account acc = DatabaseHandler.getAccount(accNum);
            if (acc == null) {
                JOptionPane.showMessageDialog(frame, "Account not found.");
                return;
            }

            if (!acc.withdraw(amount)) {
                JOptionPane.showMessageDialog(frame, "Insufficient balance!");
                return;
            }

            DatabaseHandler.updateAccount(acc);
            DatabaseHandler.saveTransaction(new Transaction(0, accNum, "Withdrawal", amount));

            JOptionPane.showMessageDialog(frame, "Withdrawal successful!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input!");
        }
    }

    private void viewAccounts() {
        ArrayList<Account> accounts = DatabaseHandler.getAllAccounts();
        txtArea.setText("");
        for (Account acc : accounts) {
            txtArea.append(acc.displayInfo() + "\n");
        }
    }

    private void applyLoan() {
        try {
            int accNum = Integer.parseInt(txtAccNum.getText());
            String loanType = JOptionPane.showInputDialog(frame, "Enter loan type:");
            double amount = Double.parseDouble(JOptionPane.showInputDialog(frame, "Enter loan amount:"));
            double interest = Double.parseDouble(JOptionPane.showInputDialog(frame, "Enter interest rate (e.g., 5 for 5%):"));

            Account acc = DatabaseHandler.getAccount(accNum);
            if (acc == null) {
                JOptionPane.showMessageDialog(frame, "Account not found.");
                return;
            }

            Loan loan = new Loan(0, accNum, amount, loanType, interest);
            DatabaseHandler.saveLoan(loan);

            JOptionPane.showMessageDialog(frame, "Loan applied! Monthly installment: " + loan.calculateInstallment());
        } catch (HeadlessException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for loan!");
        }
    }

    private void transfer() {
        try {
            int sourceAccNum = Integer.parseInt(txtAccNum.getText());
            int targetAccNum = Integer.parseInt(txtTargetAcc.getText());
            double amount = Double.parseDouble(txtAmount.getText());

            if (amount <= 0) {
                JOptionPane.showMessageDialog(frame, "Amount must be positive.");
                return;
            }

            Account sourceAcc = DatabaseHandler.getAccount(sourceAccNum);
            Account targetAcc = DatabaseHandler.getAccount(targetAccNum);

            if (sourceAcc == null || targetAcc == null) {
                JOptionPane.showMessageDialog(frame, "One or both accounts not found.");
                return;
            }

            if (!sourceAcc.withdraw(amount)) {
                JOptionPane.showMessageDialog(frame, "Insufficient balance for transfer.");
                return;
            }

            targetAcc.deposit(amount);

            DatabaseHandler.updateAccount(sourceAcc);
            DatabaseHandler.updateAccount(targetAcc);

            DatabaseHandler.saveTransaction(new Transaction(0, sourceAccNum, "Transfer Out", amount));
            DatabaseHandler.saveTransaction(new Transaction(0, targetAccNum, "Transfer In", amount));

            JOptionPane.showMessageDialog(frame, "Transfer successful!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainGUI::new);
    }
}
