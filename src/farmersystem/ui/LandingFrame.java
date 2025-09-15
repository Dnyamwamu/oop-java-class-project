package farmersystem.ui;

import javax.swing.*;
import java.awt.*;
import org.jfree.chart.*;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.*;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

/**
 * Landing screen with logo, farmer picture, chart, and stats.
 */
public class LandingFrame extends JFrame {

    public LandingFrame() {
        setTitle("Farmer Registration and ProfilingSystem - Welcome");
        setSize(1200, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // --- Top Logo ---
        JLabel logoLabel = new JLabel();
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        logoLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        java.net.URL logoURL = getClass().getResource("/logo.png");
        if (logoURL != null) {
            ImageIcon logoIcon = new ImageIcon(logoURL);
            Image scaledLogo = logoIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            logoLabel.setIcon(new ImageIcon(scaledLogo));
        } else {
            logoLabel.setText("FARMER REGISTRATION AND PROFILING SYSTEM");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 28));
        }
        mainPanel.add(logoLabel, BorderLayout.NORTH);

        // --- Center: Picture + Stats ---
        JPanel centerPanel = new JPanel(new GridLayout(1, 2));

        // Left: Farmer picture
        JLabel picLabel = new JLabel();
        picLabel.setHorizontalAlignment(SwingConstants.CENTER);

        java.net.URL imgURL = getClass().getResource("/farmer.png");
        if (imgURL != null) {
            ImageIcon icon = new ImageIcon(imgURL);
            Image scaled = icon.getImage().getScaledInstance(400, 400, Image.SCALE_SMOOTH);
            picLabel.setIcon(new ImageIcon(scaled));
        } else {
picLabel.setText("<html><div style='text-align:center; width:400px;'>"
        + "FARMER REGISTRATION AND PROFILING SYSTEM is a digital platform designed to register farmers, "
        + "store their personal and farm details, and profile them for easy access, analysis, and decision-making. "
        + "It provides a secure way to manage farmer data, track growth trends, and support planning by generating "
        + "statistics, reports, and visual insights."
        + "</div></html>");            picLabel.setFont(new Font("Arial", Font.ITALIC, 20));
        }
        centerPanel.add(picLabel);
        

        // Right: Chart + stats
        JPanel statsPanel = new JPanel(new BorderLayout());

        // --- Chart Data (dummy values) ---
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(10, "Farmers", "2022");
        dataset.addValue(15, "Farmers", "2023");
        dataset.addValue(20, "Farmers", "2024");

        JFreeChart chart = ChartFactory.createBarChart(
                "Farmer Growth", "Year", "Number",
                dataset, PlotOrientation.VERTICAL,
                false, true, false
        );
        ChartPanel chartPanel = new ChartPanel(chart);
        statsPanel.add(chartPanel, BorderLayout.CENTER);

        // --- Extra Stats Cards ---
        JPanel cardPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cardPanel.add(makeStatCard("👩‍🌾 Farmers", "200"));
        cardPanel.add(makeStatCard("📈 Growth", "20%"));
        cardPanel.add(makeStatCard("🏢 Co-ops", "15"));
        statsPanel.add(cardPanel, BorderLayout.SOUTH);

        centerPanel.add(statsPanel);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // --- Bottom Buttons ---
        JPanel buttonPanel = new JPanel();
        JButton btnLogin = new JButton("Login");
        JButton btnSignup = new JButton("Sign Up");
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnSignup);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Button actions
        btnLogin.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        btnSignup.addActionListener(e -> {
            new SignupFrame().setVisible(true);
            dispose();
        });
    }

    // --- Helper: Create a stat card ---
    private JPanel makeStatCard(String title, String value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 20));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LandingFrame().setVisible(true));
    }
}