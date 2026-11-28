package database;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Handles the connection between the application and MySQL database.
 *
 * Credentials are never stored in source code. They are read, in this order, from:
 *   1. environment variables  DB_URL, DB_USER, DB_PASSWORD
 *   2. a local file named db.properties in the project root (keys: db.url, db.user, db.password)
 *      -- this file is listed in .gitignore, copy db.properties.example to create it
 * If no password is found, getConnection() throws a SQLException that explains what to do.
 */
public class DatabaseConnection {

    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/pet_adoption";
    private static final String DEFAULT_USER = "root";
    private static final String CONFIG_FILE = "db.properties";

    private static final Properties FILE_CONFIG = loadFileConfig();

    private static Properties loadFileConfig() {
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(CONFIG_FILE)) {
            props.load(in);
        } catch (IOException e) {
            // No db.properties file: that's fine, environment variables may be used instead.
        }
        return props;
    }

    private static String setting(String envName, String fileKey, String fallback) {
        String value = System.getenv(envName);
        if (value == null || value.isEmpty()) {
            value = FILE_CONFIG.getProperty(fileKey);
        }
        return (value == null || value.isEmpty()) ? fallback : value;
    }

    /** Opens a new connection. Callers must close it (use try-with-resources). */
    public static Connection getConnection() throws SQLException {
        String password = setting("DB_PASSWORD", "db.password", null);
        if (password == null) {
            throw new SQLException(
                "Database password is not configured. Set the DB_PASSWORD environment variable "
              + "or create db.properties (see db.properties.example).");
        }
        return DriverManager.getConnection(
            setting("DB_URL", "db.url", DEFAULT_URL),
            setting("DB_USER", "db.user", DEFAULT_USER),
            password);
    }

    /** Closes a connection quietly; kept for older code that does not use try-with-resources. */
    public static void closeConnection(Connection connection) {
        if (connection == null) {
            return;
        }
        try {
            connection.close();
        } catch (SQLException e) {
            System.err.println("Could not close database connection: " + e.getMessage());
        }
    }

    /** Quick manual check: java -cp "out;lib/*" database.DatabaseConnection */
    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
    }
}
