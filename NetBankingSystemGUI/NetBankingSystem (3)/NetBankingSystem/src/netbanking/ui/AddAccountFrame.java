package netbanking.ui;

import javax.swing.*;
import java.awt.*;

import netbanking.model.Clients;
import netbanking.service.AccountService;

public class AddAccountFrame extends JFrame {

    private final Clients loggedInUser;

    private JTextField txtBankName;
    private JTextField txtAccNum;
    private JTextField txtBalance;

    public AddAccountFrame(Clients user) {
        this.loggedInUser = user;

        setTitle("Add Bank Account");
        setSize(400, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JLabel lblBankName = new JLabel("Bank Name:");
        JLabel lblAccNum = new JLabel("Account No:");
        JLabel lblBalance = new JLabel("Initial Balance:");

        txtBankName = new JTextField(20);
        txtAccNum = new JTextField(20);
        txtBalance = new JTextField(20);

        JButton btnSave = new JButton("Save");
        btnSave.addActionListener(e -> handleSave());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblBankName, gbc);
        gbc.gridx = 1;
        panel.add(txtBankName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(lblAccNum, gbc);
        gbc.gridx = 1;
        panel.add(txtAccNum, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(lblBalance, gbc);
        gbc.gridx = 1;
        panel.add(txtBalance, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(btnSave, gbc);

        add(panel);
    }

    private void handleSave() {
        String bankName = txtBankName.getText().trim();
        String accNum = txtAccNum.getText().trim();
        String balText = txtBalance.getText().trim();

        double balance;
        try {
            balance = Double.parseDouble(balText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid balance amount!");
            return;
        }

        String result = AccountService.addBankAccount(
                loggedInUser,
                bankName,
                accNum,
                balance);

        if ("OK".equals(result)) {
            JOptionPane.showMessageDialog(this, "Bank Account Added Successfully!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
