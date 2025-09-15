package farmersystem.model;

/**
 * Simple User model
 */
public class User {
    private String username;
    private String password;
    private int role; // 1 = admin, 2 = user

    public User() {}

    public User(String username, String password, int role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getRole() { return role; }
    public boolean isAdmin() { return role == 1; }

    public void setPassword(String pw) { this.password = pw; }
    public void setRole(int role) { this.role = role; }
}