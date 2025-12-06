package netbanking.ui;

import javax.swing.*;
import java.awt.*;

import netbanking.model.BankAccount;
import netbanking.model.Clients;
import netbanking.service.AccountService;

public class DeleteAccountFrame extends JFrame {

    private final Clients loggedInUser;
    private JComboBox<String> accBox;

    public DeleteAccountFrame(Clients user) {
        this.loggedInUser = user;

        setTitle("Delete Bank Account");
        setSize(350, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {

        JLabel lblAcc = new JLabel("Select Account:");

        accBox = new JComboBox<>();
        for (BankAccount acc : loggedInUser.getAccounts()) {
            accBox.addItem(acc.getAccountNumber());
        }

        JButton btnDelete = new JButton("Delete");
        btnDelete.addActionListener(e -> handleDelete());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblAcc, gbc);

        gbc.gridx = 1;
        panel.add(accBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        panel.add(btnDelete, gbc);

        add(panel);
    }

    private void handleDelete() {

        String accNum = (String) accBox.getSelectedItem();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete account " + accNum + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION)
            return;

        String res = AccountService.deleteBankAccount(loggedInUser, accNum);

        if ("OK".equals(res)) {
            JOptionPane.showMessageDialog(this, "Account Deleted Successfully!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, res, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
