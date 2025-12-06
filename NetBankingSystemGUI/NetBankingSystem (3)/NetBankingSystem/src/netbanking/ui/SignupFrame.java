package netbanking.ui;

import javax.swing.*;
import java.awt.*;

import netbanking.model.Clients;
import netbanking.repository.ClientsRepository;
import netbanking.util.InputValidator;

public class SignupFrame extends JFrame {

    private JTextField txtMobile;
    private JTextField txtName;
    private JPasswordField txtMPIN;
    private JPasswordField txtConfirmMPIN;

    public SignupFrame() {

        setTitle("User Registration");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {

        JLabel lblMobile = new JLabel("Mobile Number:");
        JLabel lblName = new JLabel("Full Name:");
        JLabel lblMPIN = new JLabel("Set MPIN:");
        JLabel lblConfirmMPIN = new JLabel("Confirm MPIN:");

        txtMobile = new JTextField(15);
        txtName = new JTextField(15);
        txtMPIN = new JPasswordField(15);
        txtConfirmMPIN = new JPasswordField(15);

        JButton btnRegister = new JButton("Register");
        btnRegister.addActionListener(e -> handleRegistration());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblMobile, gbc);
        gbc.gridx = 1;
        panel.add(txtMobile, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(lblName, gbc);
        gbc.gridx = 1;
        panel.add(txtName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(lblMPIN, gbc);
        gbc.gridx = 1;
        panel.add(txtMPIN, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(lblConfirmMPIN, gbc);
        gbc.gridx = 1;
        panel.add(txtConfirmMPIN, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(btnRegister, gbc);

        add(panel);
    }

    private void handleRegistration() {

        String mobile = txtMobile.getText().trim();
        String name = txtName.getText().trim();
        String mpin = new String(txtMPIN.getPassword());
        String confirm = new String(txtConfirmMPIN.getPassword());

        // VALIDATIONS
        if (!InputValidator.isValidMobile(mobile)) {
            JOptionPane.showMessageDialog(this, "Enter valid 10-digit mobile number!");
            return;
        }

        if (ClientsRepository.mobileExists(mobile)) {
            JOptionPane.showMessageDialog(this, "Mobile already registered!");
            return;
        }

        if (!InputValidator.isValidName(name)) {
            JOptionPane.showMessageDialog(this, "Enter a valid name!");
            return;
        }

        if (!InputValidator.isValidMPIN(mpin)) {
            JOptionPane.showMessageDialog(this, "MPIN must be exactly 4 digits!");
            return;
        }

        if (!mpin.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "MPIN and Confirm MPIN do not match!");
            return;
        }

        // CREATE USER
        Clients newUser = new Clients(mobile, name, mpin);
        ClientsRepository.addClient(newUser);

        JOptionPane.showMessageDialog(this, "Registration Successful!");
        dispose(); // close signup window
    }
}
