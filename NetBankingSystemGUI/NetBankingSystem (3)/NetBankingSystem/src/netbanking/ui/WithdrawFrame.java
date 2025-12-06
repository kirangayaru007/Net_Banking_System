package netbanking.ui;

import javax.swing.*;
import java.awt.*;

import netbanking.model.BankAccount;
import netbanking.model.Clients;
import netbanking.service.AccountService;

public class WithdrawFrame extends JFrame {

    private final Clients loggedInUser;

    private JComboBox<String> accountBox;
    private JTextField amountField;

    public WithdrawFrame(Clients user) {
        this.loggedInUser = user;

        setTitle("Withdraw Money");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {

        JLabel lblAcc = new JLabel("Select Account:");
        JLabel lblAmount = new JLabel("Amount:");

        accountBox = new JComboBox<>();
        for (BankAccount acc : loggedInUser.getAccounts()) {
            accountBox.addItem(acc.getAccountNumber());
        }

        amountField = new JTextField(15);

        JButton btnWithdraw = new JButton("Withdraw");
        btnWithdraw.addActionListener(e -> handleWithdraw());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblAcc, gbc);
        gbc.gridx = 1;
        panel.add(accountBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(lblAmount, gbc);
        gbc.gridx = 1;
        panel.add(amountField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(btnWithdraw, gbc);

        add(panel);
    }

    private void handleWithdraw() {

        String accNum = (String) accountBox.getSelectedItem();
        String amtText = amountField.getText().trim();
        double amount;

        try {
            amount = Double.parseDouble(amtText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
            return;
        }

        String result = AccountService.withdrawMoney(loggedInUser, accNum, amount);

        if ("OK".equals(result)) {
            JOptionPane.showMessageDialog(this, "Withdrawal Successful!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
