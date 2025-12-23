package bankingsystem;

import java.sql.*;
import java.util.ArrayList;

public class DatabaseHandler {

    private static final String URL = "jdbc:mysql://localhost:3306/banking_system";
    private static final String USER = "root"; 
    private static final String PASSWORD = "FRIB2230res@"; 

    
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    
    public static boolean saveAccount(Account account) {
        String sql = "INSERT INTO accounts (account_number, customer_name, mobile_number, balance) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            
            if (getAccount(account.getAccountNumber()) != null) {
                return false; 
            }

            stmt.setInt(1, account.getAccountNumber());
            stmt.setString(2, account.getCustomerName());
            stmt.setString(3, account.getMobileNumber());
            stmt.setDouble(4, account.getBalance());
            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public static Account getAccount(int accNum) {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, accNum);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Account(
                    rs.getInt("account_number"),
                    rs.getString("customer_name"),
                    rs.getString("mobile_number"),
                    rs.getDouble("balance")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    
    public static boolean updateAccount(Account account) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, account.getBalance());
            stmt.setInt(2, account.getAccountNumber());
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public static boolean saveTransaction(Transaction transaction) {
        String sql = "INSERT INTO transactions (account_number, transaction_type, amount) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, transaction.getAccountNumber());
            stmt.setString(2, transaction.getType());
            stmt.setDouble(3, transaction.getAmount());
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public static ArrayList<Account> getAllAccounts() {
        ArrayList<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Account acc = new Account(
                    rs.getInt("account_number"),
                    rs.getString("customer_name"),
                    rs.getString("mobile_number"),
                    rs.getDouble("balance")
                );
                list.add(acc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
public static ArrayList<Account> filterAccounts(String name, String mobile, double minBalance, double maxBalance) {
    ArrayList<Account> list = new ArrayList<>();
    String sql = "SELECT * FROM accounts WHERE balance BETWEEN ? AND ?"
               + (name.isEmpty() ? "" : " AND customer_name LIKE ?")
               + (mobile.isEmpty() ? "" : " AND mobile LIKE ?");

    try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setDouble(1, minBalance);
        stmt.setDouble(2, maxBalance);

        int index = 3;
        if (!name.isEmpty()) {
            stmt.setString(index++, "%" + name + "%");
        }
        if (!mobile.isEmpty()) {
            stmt.setString(index, "%" + mobile + "%");
        }

        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Account acc = new Account(
                rs.getInt("account_number"),
                rs.getString("customer_name"),
                rs.getString("mobile"),
                rs.getDouble("balance")
            );
            list.add(acc);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}

   
    public static boolean saveLoan(Loan loan) {
        String sql = "INSERT INTO loans (account_number, loan_amount, loan_type, interest_rate) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, loan.getAccountNumber());
            stmt.setDouble(2, loan.getAmount());
            stmt.setString(3, loan.getLoanType());
            stmt.setDouble(4, loan.getInterestRate());
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
