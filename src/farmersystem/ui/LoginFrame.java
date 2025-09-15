package farmersystem.ui;

import farmersystem.db.DBUtil;
import farmersystem.model.User;
import farmersystem.service.UserService;
import java.awt.*;
import javax.swing.*;

/**
 * Login frame - checks users table (including admin).
 */
public class LoginFrame extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPass;
    private UserService userService = new UserService();

    public LoginFrame() {
        DBUtil.initDatabase(); // ensure tables + admin exist
        setTitle("Farmer Registration and Profiling System - Login");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main split panel (left: image, right: login form)
        JPanel mainPanel = new JPanel(new BorderLayout());

        // --- Left: Logo ---
JLabel logoLabel = new JLabel();
logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

// Try to load logo.png from resources
java.net.URL imgURL = getClass().getResource("/logo.png");
if (imgURL != null) {
    ImageIcon icon = new ImageIcon(imgURL);
    Image scaled = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
    logoLabel.setIcon(new ImageIcon(scaled));
} else {
    System.err.println("⚠ logo.png not found in classpath!");
    logoLabel.setText("No Logo");
}

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(Color.WHITE);
        leftPanel.add(logoLabel, BorderLayout.CENTER);

        // --- Right: Login Form ---
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Username:"));
        txtUser = new JTextField();
        formPanel.add(txtUser);

        formPanel.add(new JLabel("Password:"));
        txtPass = new JPasswordField();
        formPanel.add(txtPass);

        JButton btnLogin = new JButton("Login");
        JButton btnSignup = new JButton("Sign Up");
        JButton btnHome = new JButton("Home");

        formPanel.add(btnLogin);
        // formPanel.add(btnSignup);
        formPanel.add(btnHome);

        // Add panels
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(formPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Event handlers
        btnLogin.addActionListener(e -> doLogin());
        btnSignup.addActionListener(e -> {
            new SignupFrame().setVisible(true);
            dispose();
        });
        btnHome.addActionListener(e -> {
            new LandingFrame().setVisible(true);
            dispose();
        });
    }

    private void doLogin() {
        String user = txtUser.getText().trim();
        String pass = new String(txtPass.getPassword());
        User u = userService.authenticate(user, pass);
        if (u != null) {
            if (u.isAdmin()) {
                new AdminDashboard().setVisible(true);
            } else {
                new UserDashboard(u.getUsername()).setVisible(true);
            }
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials", "Login failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}