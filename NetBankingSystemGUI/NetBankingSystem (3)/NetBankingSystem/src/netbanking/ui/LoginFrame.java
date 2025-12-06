package netbanking.ui;

import javax.swing.*;
import java.awt.*;

import netbanking.model.Clients;
import netbanking.service.AuthenticationService;

public class LoginFrame extends JFrame {

    private JTextField txtMobile;
    private JPasswordField txtMPIN;

    public LoginFrame() {

        setTitle("NetBanking - Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {

        // MAIN PANEL (Vertical layout)
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50)); // big margins

        JLabel lblTitle = new JLabel("Login to NetBanking");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblMobile = new JLabel("Mobile Number:");
        txtMobile = new JTextField(15);

        JLabel lblMPIN = new JLabel("MPIN:");
        txtMPIN = new JPasswordField(15);

        JButton btnLogin = new JButton("Login");
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnRegister = new JButton("New User? Register");
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnLogin.addActionListener(e -> handleLogin());
        btnRegister.addActionListener(e -> new SignupFrame());

        // Add spacing + components
        panel.add(lblTitle);
        panel.add(Box.createVerticalStrut(15));

        panel.add(lblMobile);
        panel.add(txtMobile);
        panel.add(Box.createVerticalStrut(15));

        panel.add(lblMPIN);
        panel.add(txtMPIN);
        panel.add(Box.createVerticalStrut(20));

        panel.add(btnLogin);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnRegister);

        add(panel);
    }

    private void handleLogin() {

        String mobile = txtMobile.getText().trim();
        String mpin = new String(txtMPIN.getPassword());

        Clients user = AuthenticationService.login(mobile, mpin);

        if (user != null) {
            JOptionPane.showMessageDialog(this, "Login successful!");
            dispose();
            new DashboardFrame(user);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid Mobile Number or MPIN!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
