package banking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    private JTextField accountField;
    private JPasswordField pinField;
    private BankDAO dao;

    public LoginFrame() {
        dao = new BankDAO();
        setTitle("Banking Management System - Login");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        buildUI();
        setVisible(true);
    }

    private void buildUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 60, 114));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel title = new JLabel("Banking Management System");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        JLabel accLabel = new JLabel("Account No:");
        accLabel.setForeground(Color.WHITE);
        panel.add(accLabel, gbc);

        gbc.gridx = 1;
        accountField = new JTextField(15);
        panel.add(accountField, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setForeground(Color.WHITE);
        panel.add(pinLabel, gbc);

        gbc.gridx = 1;
        pinField = new JPasswordField(15);
        panel.add(pinField, gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        JButton loginBtn = new JButton("Customer Login");
        loginBtn.setBackground(new Color(0, 123, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.addActionListener(e -> authenticate());
        panel.add(loginBtn, gbc);

        gbc.gridx = 1;
        JButton adminBtn = new JButton("Admin Login");
        adminBtn.setBackground(new Color(220, 53, 69));
        adminBtn.setForeground(Color.WHITE);
        adminBtn.addActionListener(e -> adminLogin());
        panel.add(adminBtn, gbc);

        add(panel);
    }

    private void authenticate() {
        String accNo = accountField.getText().trim();
        String pin = new String(pinField.getPassword()).trim();

        if (accNo.isEmpty() || pin.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fields cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Account acc = dao.authenticate(accNo, pin);
        if (acc != null) {
            dispose();
            new DashboardFrame(acc, dao);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid account number or PIN.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void adminLogin() {
        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        Object[] fields = {"Username:", userField, "Password:", passField};
        int result = JOptionPane.showConfirmDialog(this, fields, "Admin Login", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String user = userField.getText().trim();
            String pass = new String(passField.getPassword()).trim();
            if (dao.authenticateAdmin(user, pass)) {
                dispose();
                new AdminFrame(dao);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid admin credentials.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
