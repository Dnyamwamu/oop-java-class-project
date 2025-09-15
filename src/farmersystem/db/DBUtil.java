package farmersystem.db;

import java.sql.*;

/**
 * DBUtil - manages SQLite connection and initialization.
 * Creates the DB file farmers.db and required tables on first run.
 */
public class DBUtil {
    private static final String DB_URL = "jdbc:sqlite:farmers.db";

    // Call this at application startup
    public static void initDatabase() {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                try (Statement st = conn.createStatement()) {
                    // users: username unique, password, role (1=admin,2=user)
                    st.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS users (" +
                        "username TEXT PRIMARY KEY, " +
                        "password TEXT NOT NULL, " +
                        "role INTEGER NOT NULL)"
                    );

                    // farmers
                    st.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS farmers (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "name TEXT, " +
                        "national_id TEXT UNIQUE, " +
                        "phone TEXT, " +
                        "farming_types TEXT, " +    // semicolon separated
                        "acreage REAL, " +
                        "gender TEXT, " +
                        "value_chain TEXT, " +
                        "education TEXT, " +
                        "household_size INTEGER, " +
                        "experience_years INTEGER, " +
                        "dob TEXT, " +              // store ISO date as TEXT
                        "photo_path TEXT, " +
                        "registered_by TEXT, " +
                        "date_registered TEXT)"
                    );

                    // projects (one-to-many example)
                    st.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS projects (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "farmer_id INTEGER, " +
                        "project_name TEXT, " +
                        "start_date TEXT, " +
                        "status TEXT, " +
                        "notes TEXT, " +
                        "FOREIGN KEY(farmer_id) REFERENCES farmers(id) ON DELETE CASCADE)"
                    );
                }
                // ensure admin exists
                ensureAdmin();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Make sure admin user exists
    private static void ensureAdmin() {
        String sql = "INSERT OR IGNORE INTO users(username,password,role) VALUES(?,?,?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "admin");
            ps.setString(2, "admin123");
            ps.setInt(3, 1);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Obtain a DB connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
}