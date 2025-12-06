package netbanking.ui;

import javax.swing.*;
import java.awt.*;

import netbanking.model.Clients;
import netbanking.service.AuthenticationService;

public class ChangeMPINFrame extends JFrame {

    private final Clients loggedInUser;

    private JPasswordField txtOldMPIN;
    private JPasswordField txtNewMPIN;
    private JPasswordField txtConfirmMPIN;

    public ChangeMPINFrame(Clients user) {
        this.loggedInUser = user;

        setTitle("Change MPIN");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {

        JLabel lblOld = new JLabel("Old MPIN:");
        JLabel lblNew = new JLabel("New MPIN:");
        JLabel lblConfirm = new JLabel("Confirm New MPIN:");

        txtOldMPIN = new JPasswordField(15);
        txtNewMPIN = new JPasswordField(15);
        txtConfirmMPIN = new JPasswordField(15);

        JButton btnChange = new JButton("Change MPIN");
        btnChange.addActionListener(e -> handleChange());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblOld, gbc);
        gbc.gridx = 1;
        panel.add(txtOldMPIN, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(lblNew, gbc);
        gbc.gridx = 1;
        panel.add(txtNewMPIN, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(lblConfirm, gbc);
        gbc.gridx = 1;
        panel.add(txtConfirmMPIN, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(btnChange, gbc);

        add(panel);
    }

    private void handleChange() {

        String oldPin = new String(txtOldMPIN.getPassword());
        String newPin = new String(txtNewMPIN.getPassword());
        String confirmPin = new String(txtConfirmMPIN.getPassword());

        String result = AuthenticationService.changeMPIN(
                loggedInUser,
                oldPin,
                newPin,
                confirmPin);

        if ("OK".equals(result)) {
            JOptionPane.showMessageDialog(this, "MPIN changed successfully!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
