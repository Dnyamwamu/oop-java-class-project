package farmersystem.ui;

import farmersystem.service.UserService;

import javax.swing.*;
import java.awt.*;

/**
 * Simple sign-up form - creates normal user (role=2)
 */
public class SignupFrame extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPass;
    private UserService userService = new UserService();

    public SignupFrame() {
        setTitle("Sign Up");
        setSize(420,220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridLayout(4,2,8,8));
        p.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        p.add(new JLabel("Username:"));
        txtUser = new JTextField(); p.add(txtUser);
        p.add(new JLabel("Password:"));
        txtPass = new JPasswordField(); p.add(txtPass);
        JButton btnRegister = new JButton("Register");
        JButton btnBack = new JButton("Back");
        p.add(btnRegister); p.add(btnBack);
        add(p);

        btnRegister.addActionListener(e -> {
            String u = txtUser.getText().trim();
            String pw = new String(txtPass.getPassword());
            if (u.isEmpty() || pw.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete fields");
                return;
            }
            boolean ok = userService.registerUser(u, pw, 2);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Registered. Login now.");
                new LoginFrame().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed (username may exist).");
            }
        });

        btnBack.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }
}