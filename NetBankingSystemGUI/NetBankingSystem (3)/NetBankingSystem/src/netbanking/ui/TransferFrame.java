package netbanking.ui;

import javax.swing.*;
import java.awt.*;

import netbanking.model.Clients;
import netbanking.model.BankAccount;
import netbanking.service.AccountService;

public class TransferFrame extends JFrame {

    private final Clients loggedInUser;

    private JComboBox<String> fromAccountBox;
    private JTextField toAccountField;
    private JTextField amountField;

    public TransferFrame(Clients user) {
        this.loggedInUser = user;

        setTitle("Money Transfer");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {

        JLabel fromLabel = new JLabel("From Account:");
        JLabel toLabel = new JLabel("To Account Number:");
        JLabel amountLabel = new JLabel("Amount:");

        fromAccountBox = new JComboBox<>();
        for (BankAccount acc : loggedInUser.getAccounts()) {
            fromAccountBox.addItem(acc.getAccountNumber());
        }

        toAccountField = new JTextField(20);
        amountField = new JTextField(20);

        JButton btnTransfer = new JButton("Transfer");
        btnTransfer.addActionListener(e -> handleTransfer());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(fromLabel, gbc);
        gbc.gridx = 1;
        panel.add(fromAccountBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(toLabel, gbc);
        gbc.gridx = 1;
        panel.add(toAccountField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(amountLabel, gbc);
        gbc.gridx = 1;
        panel.add(amountField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(btnTransfer, gbc);

        add(panel);
    }

    private void handleTransfer() {

        String fromAcc = (String) fromAccountBox.getSelectedItem();
        String toAcc = toAccountField.getText().trim();
        String amtStr = amountField.getText().trim();

        double amount;
        try {
            amount = Double.parseDouble(amtStr);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
            return;
        }

        String result = AccountService.transferMoney(
                loggedInUser,
                fromAcc,
                toAcc,
                amount);

        if ("OK".equals(result)) {
            JOptionPane.showMessageDialog(this, "Transfer Successful!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
