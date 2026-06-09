package banking;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BankDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/banking_db";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password_here"; // Change this

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Authenticate customer login
    public Account authenticate(String accountNo, String pin) {
        String sql = "SELECT * FROM accounts WHERE account_no=? AND pin=? AND status='active'";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            ps.setString(2, pin);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String type = rs.getString("account_type");
                String holder = rs.getString("holder_name");
                double balance = rs.getDouble("balance");
                String storedPin = rs.getString("pin");
                if (type.equals("Savings")) {
                    SavingsAccount acc = new SavingsAccount(accountNo, holder, balance, storedPin);
                    acc.setStatus(rs.getString("status"));
                    return acc;
                } else {
                    CurrentAccount acc = new CurrentAccount(accountNo, holder, balance, storedPin);
                    acc.setStatus(rs.getString("status"));
                    return acc;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Update balance in DB
    public synchronized void updateBalance(String accountNo, double newBalance) throws SQLException {
        String sql = "UPDATE accounts SET balance=? WHERE account_no=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newBalance);
            ps.setString(2, accountNo);
            ps.executeUpdate();
        }
    }

    // Record a transaction
    public void saveTransaction(String accountNo, String type, double amount) throws SQLException {
        String sql = "INSERT INTO transactions (account_no, type, amount, txn_date) VALUES (?,?,?,NOW())";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();
        }
    }

    // Get all transactions for an account
    public List<Transaction> getTransactions(String accountNo) {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE account_no=? ORDER BY txn_date DESC";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Transaction(
                    rs.getInt("txn_id"),
                    rs.getString("account_no"),
                    rs.getString("type"),
                    rs.getDouble("amount"),
                    rs.getTimestamp("txn_date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Create a new account (admin)
    public void saveAccount(String accountNo, String holderName, double initialBalance, String pin, String type) throws SQLException {
        String sql = "INSERT INTO accounts (account_no, holder_name, balance, pin, account_type, status) VALUES (?,?,?,?,?,'active')";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            ps.setString(2, holderName);
            ps.setDouble(3, initialBalance);
            ps.setString(4, pin);
            ps.setString(5, type);
            ps.executeUpdate();
        }
    }

    // Get all accounts (admin)
    public List<String[]> getAllAccounts() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT account_no, holder_name, balance, account_type, status FROM accounts";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("account_no"),
                    rs.getString("holder_name"),
                    String.valueOf(rs.getDouble("balance")),
                    rs.getString("account_type"),
                    rs.getString("status")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Deactivate account (admin)
    public void deactivateAccount(String accountNo) throws SQLException {
        String sql = "UPDATE accounts SET status='inactive' WHERE account_no=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            ps.executeUpdate();
        }
    }

    // Admin login
    public boolean authenticateAdmin(String username, String password) {
        String sql = "SELECT * FROM admin_users WHERE username=? AND password_hash=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, Integer.toHexString(password.hashCode()));
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
