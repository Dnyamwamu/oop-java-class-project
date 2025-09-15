package farmersystem.ui;

import farmersystem.service.FarmerService;
import farmersystem.service.UserService;
import farmersystem.util.ChartUtil;

import javax.swing.*;
import java.awt.*;

/**
 * Admin Dashboard with tabs: Manage Farmers, Manage Users, Reports
 */
public class AdminDashboard extends JFrame {
    private FarmerService farmerService = new FarmerService();
    private UserService userService = new UserService();

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Farmers", new FarmerTablePanel(null)); // null => show all
        tabs.addTab("Users", new UserManagementPanel());
        tabs.addTab("Reports", createReportsPanel());

        add(tabs, BorderLayout.CENTER);

        JButton logout = new JButton("Logout");
        logout.addActionListener(e -> { new LoginFrame().setVisible(true); dispose(); });
        add(logout, BorderLayout.SOUTH);
    }

    private JPanel createReportsPanel() {
        JPanel p = new JPanel(new GridLayout(1,2));
        p.add(ChartUtil.createFarmingTypeDistributionPanel());
        p.add(ChartUtil.createValueChainBarPanel());
        return p;
    }
}