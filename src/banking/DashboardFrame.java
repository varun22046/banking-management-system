package banking;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileWriter;
import java.util.List;

public class DashboardFrame extends JFrame {
    private Account account;
    private BankDAO dao;
    private JLabel balanceLabel;

    public DashboardFrame(Account account, BankDAO dao) {
        this.account = account;
        this.dao = dao;
        setTitle("Dashboard - Welcome, " + account.getHolderName());
        setSize(500, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        buildUI();
        setVisible(true);
    }

    private void buildUI() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(30, 60, 114));
        JLabel welcome = new JLabel("Welcome, " + account.getHolderName() + "  |  Account: " + account.getAccountNo());
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Arial", Font.BOLD, 14));
        header.add(welcome);
        panel.add(header, BorderLayout.NORTH);

        // Balance
        JPanel balPanel = new JPanel();
        balPanel.setBackground(new Color(245, 245, 245));
        balanceLabel = new JLabel("Balance: ₹" + String.format("%.2f", account.getBalance()));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        balanceLabel.setForeground(new Color(30, 60, 114));
        balPanel.add(balanceLabel);
        panel.add(balPanel, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnPanel.setBackground(new Color(245, 245, 245));

        JButton depositBtn = makeButton("Deposit", new Color(40, 167, 69));
        JButton withdrawBtn = makeButton("Withdraw", new Color(220, 53, 69));
        JButton historyBtn = makeButton("Transaction History", new Color(0, 123, 255));
        JButton reportBtn = makeButton("Export Report", new Color(255, 193, 7));
        JButton balBtn = makeButton("Check Balance", new Color(23, 162, 184));
        JButton logoutBtn = makeButton("Logout", new Color(108, 117, 125));

        depositBtn.addActionListener(e -> performDeposit());
        withdrawBtn.addActionListener(e -> performWithdraw());
        historyBtn.addActionListener(e -> showHistory());
        reportBtn.addActionListener(e -> exportReport());
        balBtn.addActionListener(e -> refreshBalance());
        logoutBtn.addActionListener(e -> logout());

        btnPanel.add(depositBtn);
        btnPanel.add(withdrawBtn);
        btnPanel.add(historyBtn);
        btnPanel.add(reportBtn);
        btnPanel.add(balBtn);
        btnPanel.add(logoutBtn);

        panel.add(btnPanel, BorderLayout.SOUTH);
        add(panel);
    }

    private JButton makeButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        return btn;
    }

    private void performDeposit() {
        String input = JOptionPane.showInputDialog(this, "Enter deposit amount:");
        if (input == null) return;
        try {
            double amount = Double.parseDouble(input);
            account.deposit(amount);
            dao.updateBalance(account.getAccountNo(), account.getBalance());
            dao.saveTransaction(account.getAccountNo(), "Deposit", amount);
            refreshBalance();
            JOptionPane.showMessageDialog(this, "Deposit successful! New balance: ₹" + String.format("%.2f", account.getBalance()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid amount.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void performWithdraw() {
        String input = JOptionPane.showInputDialog(this, "Enter withdrawal amount:");
        if (input == null) return;
        try {
            double amount = Double.parseDouble(input);
            account.withdraw(amount);
            dao.updateBalance(account.getAccountNo(), account.getBalance());
            dao.saveTransaction(account.getAccountNo(), "Withdrawal", amount);
            refreshBalance();
            JOptionPane.showMessageDialog(this, "Withdrawal successful! New balance: ₹" + String.format("%.2f", account.getBalance()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid amount.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showHistory() {
        List<Transaction> txns = dao.getTransactions(account.getAccountNo());
        String[] cols = {"Txn ID", "Type", "Amount", "Date"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (Transaction t : txns) {
            model.addRow(new Object[]{t.getTxnId(), t.getType(), "₹" + t.getAmount(), t.getTxnDate()});
        }
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(450, 250));
        JOptionPane.showMessageDialog(this, scroll, "Transaction History", JOptionPane.PLAIN_MESSAGE);
    }

    private void exportReport() {
        List<Transaction> txns = dao.getTransactions(account.getAccountNo());
        try (FileWriter fw = new FileWriter("report_" + account.getAccountNo() + ".txt")) {
            fw.write("Transaction Report - Account: " + account.getAccountNo() + "\n");
            fw.write("Holder: " + account.getHolderName() + "\n");
            fw.write("========================================\n");
            for (Transaction t : txns) {
                fw.write(t.getDetails() + "\n");
            }
            fw.write("========================================\n");
            fw.write("Current Balance: ₹" + account.getBalance() + "\n");
            JOptionPane.showMessageDialog(this, "Report exported to report_" + account.getAccountNo() + ".txt");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error exporting report: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshBalance() {
        balanceLabel.setText("Balance: ₹" + String.format("%.2f", account.getBalance()));
    }

    private void logout() {
        dispose();
        new LoginFrame();
    }
}
