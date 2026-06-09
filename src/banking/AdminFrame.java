package banking;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminFrame extends JFrame {
    private BankDAO dao;

    public AdminFrame(BankDAO dao) {
        this.dao = dao;
        setTitle("Admin Panel - Banking Management System");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        buildUI();
        setVisible(true);
    }

    private void buildUI() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(new Color(220, 53, 69));
        JLabel title = new JLabel("Admin Panel");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        header.add(title);
        panel.add(header, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(new Color(245, 245, 245));

        JButton createBtn = new JButton("Create Account");
        JButton viewBtn = new JButton("View All Accounts");
        JButton deactivateBtn = new JButton("Deactivate Account");
        JButton logoutBtn = new JButton("Logout");

        styleButton(createBtn, new Color(40, 167, 69));
        styleButton(viewBtn, new Color(0, 123, 255));
        styleButton(deactivateBtn, new Color(255, 153, 0));
        styleButton(logoutBtn, new Color(108, 117, 125));

        createBtn.addActionListener(e -> createAccount());
        viewBtn.addActionListener(e -> viewAllAccounts());
        deactivateBtn.addActionListener(e -> deactivateAccount());
        logoutBtn.addActionListener(e -> { dispose(); new LoginFrame(); });

        btnPanel.add(createBtn);
        btnPanel.add(viewBtn);
        btnPanel.add(deactivateBtn);
        btnPanel.add(logoutBtn);

        panel.add(btnPanel, BorderLayout.CENTER);
        add(panel);
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
    }

    private void createAccount() {
        JTextField accNo = new JTextField();
        JTextField name = new JTextField();
        JTextField balance = new JTextField();
        JTextField pin = new JTextField();
        String[] types = {"Savings", "Current"};
        JComboBox<String> typeBox = new JComboBox<>(types);

        Object[] fields = {
            "Account No:", accNo,
            "Holder Name:", name,
            "Initial Balance:", balance,
            "PIN:", pin,
            "Account Type:", typeBox
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Create New Account", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                if (accNo.getText().isEmpty() || name.getText().isEmpty() || pin.getText().isEmpty())
                    throw new Exception("All fields are required.");
                double bal = Double.parseDouble(balance.getText());
                dao.saveAccount(accNo.getText(), name.getText(), bal, pin.getText(), (String) typeBox.getSelectedItem());
                JOptionPane.showMessageDialog(this, "Account created successfully!");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid balance amount.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void viewAllAccounts() {
        List<String[]> accounts = dao.getAllAccounts();
        String[] cols = {"Account No", "Holder Name", "Balance", "Type", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (String[] row : accounts) model.addRow(row);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(550, 300));
        JOptionPane.showMessageDialog(this, scroll, "All Accounts", JOptionPane.PLAIN_MESSAGE);
    }

    private void deactivateAccount() {
        String accNo = JOptionPane.showInputDialog(this, "Enter Account No to deactivate:");
        if (accNo != null && !accNo.isEmpty()) {
            try {
                dao.deactivateAccount(accNo.trim());
                JOptionPane.showMessageDialog(this, "Account deactivated successfully.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
