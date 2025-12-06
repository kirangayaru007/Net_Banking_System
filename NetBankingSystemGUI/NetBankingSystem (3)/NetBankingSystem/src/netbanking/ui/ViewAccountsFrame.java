package netbanking.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import netbanking.model.Clients;
import netbanking.model.BankAccount;

public class ViewAccountsFrame extends JFrame {

    private final Clients loggedInUser;

    public ViewAccountsFrame(Clients user) {
        this.loggedInUser = user;

        setTitle("Your Bank Accounts");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initTable();
        setVisible(true);
    }

    private void initTable() {

        String[] columns = { "Bank Name", "Account Number", "Balance" };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        // Add all accounts to table
        for (BankAccount acc : loggedInUser.getAccounts()) {
            model.addRow(new Object[] {
                    acc.getBankName(),
                    acc.getAccountNumber(),
                    acc.getBalance()
            });
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);
    }
}
