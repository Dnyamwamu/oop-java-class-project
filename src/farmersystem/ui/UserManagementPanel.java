package farmersystem.ui;

import farmersystem.model.User;
import farmersystem.service.UserService;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class UserManagementPanel extends JPanel {
    private UserService userService = new UserService();
    private JTable table;
    private DefaultTableModel model;

    public UserManagementPanel() {
        setLayout(new BorderLayout());

        // Table setup
        model = new DefaultTableModel(new String[]{"Username", "Role"}, 0);
        table = new JTable(model);
        loadUsers();

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton deleteBtn = new JButton("Delete User");
        JButton refreshBtn = new JButton("Refresh");

        btnPanel.add(deleteBtn);
        btnPanel.add(refreshBtn);
        add(btnPanel, BorderLayout.SOUTH);

        // Button actions
        deleteBtn.addActionListener(e -> deleteUser());
        refreshBtn.addActionListener(e -> loadUsers());
    }

    private void loadUsers() {
        model.setRowCount(0); // clear table
        List<User> users = userService.getAllUsers();
        for (User u : users) {
            model.addRow(new Object[]{u.getUsername(), u.isAdmin() ? "Admin" : "User"});
        }
    }

    private void deleteUser() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a user to delete.");
            return;
        }

        String username = (String) model.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete user " + username + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            userService.deleteUser(username);
            loadUsers();
        }
    }
}