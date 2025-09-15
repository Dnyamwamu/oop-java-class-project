package farmersystem;

import farmersystem.db.DBUtil;
import farmersystem.ui.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Initialize DB
        DBUtil.initDatabase();

        // Optionally set look & feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignore) {}

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}