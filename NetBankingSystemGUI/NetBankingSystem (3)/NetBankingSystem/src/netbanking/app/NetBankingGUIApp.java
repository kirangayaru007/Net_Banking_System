package netbanking.app;

import javax.swing.*;
import netbanking.ui.LoginFrame;

public class NetBankingGUIApp {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            new LoginFrame(); // first window
        });
    }
}
