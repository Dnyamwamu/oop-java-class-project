package farmersystem.service;

import farmersystem.model.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    private static final String USER_FILE = "users.txt";

    // Authenticate login
    public User authenticate(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String u = parts[0];
                    String p = parts[1];
                    String role = parts[2]; // stored as "1" (admin) or "2" (normal user)

                    if (u.equals(username) && p.equals(password)) {
                        int roleInt = role.equals("1") ? 1 : 2; // convert to int
                        return new User(u, p, roleInt);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Register a new user
    public boolean registerUser(String username, String password, int role) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE, true))) {
            writer.write(username + "," + password + "," + role);
            writer.newLine();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Get all users
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String username = parts[0];
                    String password = parts[1];
                    int role = parts[2].equals("1") ? 1 : 2;
                    users.add(new User(username, password, role));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    // Delete a user
    public void deleteUser(String username) {
        List<User> users = getAllUsers();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE))) {
            for (User u : users) {
                if (!u.getUsername().equals(username)) {
                    writer.write(u.getUsername() + "," + u.getPassword() + "," + u.getRole());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}