package netbanking.ui;

import javax.swing.*;
import java.awt.*;

import netbanking.model.Clients;

public class DashboardFrame extends JFrame {

    private final Clients loggedInUser;

    public DashboardFrame(Clients user) {
        this.loggedInUser = user;

        setTitle("NetBanking - Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JButton btnAddAccount = new JButton("Add Bank Account");
        JButton btnViewAccounts = new JButton("View Accounts");
        JButton btnLogout = new JButton("Logout");

        JButton btnDeposit = new JButton("Deposit");
        JButton btnWithdraw = new JButton("Withdraw");

        btnAddAccount.addActionListener(e -> {
            new AddAccountFrame(loggedInUser);
        });

        btnViewAccounts.addActionListener(e -> {
            new ViewAccountsFrame(loggedInUser);
        });

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(btnAddAccount);
        panel.add(btnViewAccounts);
        panel.add(btnLogout);

        add(panel);

        panel.add(btnDeposit);
        panel.add(btnWithdraw);

        btnDeposit.addActionListener(e -> {
            new DepositFrame(loggedInUser);
        });

        btnWithdraw.addActionListener(e -> {
            new WithdrawFrame(loggedInUser);
        });

        JButton btnDeleteAcc = new JButton("Delete Account");
        panel.add(btnDeleteAcc);

        btnDeleteAcc.addActionListener(e -> {
            new DeleteAccountFrame(loggedInUser);
        });

        JButton btnChangeMPIN = new JButton("Change MPIN");
        panel.add(btnChangeMPIN);

        btnChangeMPIN.addActionListener(e -> {
            new ChangeMPINFrame(loggedInUser);
        });

    }
}
