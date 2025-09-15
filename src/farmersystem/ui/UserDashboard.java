package farmersystem.ui;

import javax.swing.*;
import java.awt.*;

/**
 * User Dashboard - shows only farmers registered by this user
 */
public class UserDashboard extends JFrame {
    private String username;

    public UserDashboard(String username) {
        this.username = username;
        setTitle("User Dashboard - " + username);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("My Farmers", new FarmerTablePanel(username));
        tabs.addTab("Reports", new JPanel()); // user-specific reports if desired

        add(tabs, BorderLayout.CENTER);

        JButton logout = new JButton("Logout");
        logout.addActionListener(e -> { new LoginFrame().setVisible(true); dispose(); });
        add(logout, BorderLayout.SOUTH);
    }
}