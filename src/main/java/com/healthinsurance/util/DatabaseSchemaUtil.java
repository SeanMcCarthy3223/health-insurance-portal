package com.healthinsurance.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mindrot.jbcrypt.BCrypt;

/**
 * Utility class for initializing the database schema.
 */
public class DatabaseSchemaUtil {
    
    private static final Logger logger = LogManager.getLogger(DatabaseSchemaUtil.class);
    
    private DatabaseSchemaUtil() {
        // Private constructor to prevent instantiation
    }
    
    /**
     * Initializes the database schema. Creates tables and inserts initial data if necessary.
     */
    public static void initializeSchema() {
        logger.info("Initializing database schema");
        try (Connection conn = DatabaseUtil.getConnection()) {
            if (conn == null) {
                logger.error("Failed to get database connection. Schema initialization aborted.");
                return;
            }
            // Create tables
            createTables(conn);

            // Insert initial data
            insertInitialData(conn);

            // Reset auto-increment sequences for tables with explicit ID insertions in initial data
            resetIdSequence(conn, "users");
            resetIdSequence(conn, "policies");
            resetIdSequence(conn, "claims");
            // Beneficiaries and Payments tables do not have initial data with explicit IDs currently,
            // but if added in the future, their sequences should also be reset.
            // resetIdSequence(conn, "beneficiaries");
            // resetIdSequence(conn, "payments");


            logger.info("Database schema initialized successfully");

        } catch (SQLException e) {
            logger.error("Error initializing database schema: ", e);
        } catch (Exception e) {
            logger.error("Unexpected error during schema initialization: ", e);
        }
    }
    
    /**
     * Creates database tables if they do not already exist.
     * @param conn The database connection.
     * @throws SQLException If a database access error occurs.
     */
    private static void createTables(Connection conn) throws SQLException {
        logger.debug("Creating database tables");
        try (Statement stmt = conn.createStatement()) {
            // Users Table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "username VARCHAR(255) NOT NULL UNIQUE," +
                    "password_hash VARCHAR(255) NOT NULL," +
                    "email VARCHAR(255) NOT NULL UNIQUE," +
                    "first_name VARCHAR(255) NOT NULL," +
                    "last_name VARCHAR(255) NOT NULL," +
                    "date_of_birth DATE," +
                    "role VARCHAR(50) NOT NULL," + // e.g., ADMIN, AGENT, CUSTOMER
                    "created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP()," +
                    "updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP()" +
                    ")");
            logger.debug("Users table created or already exists.");
            // Policies Table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS policies (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "policy_number VARCHAR(255) NOT NULL UNIQUE," +
                    "user_id INT NOT NULL," +
                    "policy_type VARCHAR(255) NOT NULL," + // e.g., Health, Dental, Vision
                    "coverage_level VARCHAR(255) NOT NULL," + // e.g., Basic, Premium, Gold
                    "premium_amount DECIMAL(10, 2)," +
                    "deductible_amount DECIMAL(10, 2)," +
                    "coverage_limit DECIMAL(10, 2)," +
                    "start_date DATE NOT NULL," +
                    "end_date DATE NOT NULL," +
                    "status VARCHAR(50) NOT NULL," + // e.g., ACTIVE, EXPIRED, CANCELLED
                    "created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP()," +
                    "updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP()," +
                    "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE" +
                    ")");
            logger.debug("Policies table created or already exists.");
            // Claims Table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS claims (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "claim_number VARCHAR(255) NOT NULL UNIQUE," +
                    "policy_id INT NOT NULL," +
                    "user_id INT NOT NULL," +
                    "service_date DATE NOT NULL," +
                    "provider_name VARCHAR(255) NOT NULL," +
                    "diagnosis_code VARCHAR(255) NOT NULL," +
                    "procedure_code VARCHAR(255) NOT NULL," +
                    "claim_amount DECIMAL(10, 2) NOT NULL," +
                    "approved_amount DECIMAL(10, 2)," +
                    "status VARCHAR(50) NOT NULL," + // e.g., SUBMITTED, PROCESSING, APPROVED, DENIED
                    "denial_reason VARCHAR(1000)," +
                    "submission_date DATE NOT NULL," +
                    "processed_date DATE," +
                    "created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP()," +
                    "updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP()," +
                    "FOREIGN KEY (policy_id) REFERENCES policies(id) ON DELETE CASCADE," +
                    "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE" +
                    ")");
            logger.debug("Claims table created or already exists.");
            // Beneficiaries Table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS beneficiaries (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "policy_id INT NOT NULL," +
                    "first_name VARCHAR(255) NOT NULL," +
                    "last_name VARCHAR(255) NOT NULL," +
                    "date_of_birth DATE NOT NULL," +
                    "relationship VARCHAR(100) NOT NULL," + // e.g., Spouse, Child, Dependent
                    "ssn VARCHAR(11) NOT NULL," + // Store securely if real PII
                    "created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP()," +
                    "updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP()," +
                    "FOREIGN KEY (policy_id) REFERENCES policies(id) ON DELETE CASCADE" +
                    ")");
            logger.debug("Beneficiaries table created or already exists.");
            // Payments Table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS payments (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "policy_id INT NOT NULL," +
                    "user_id INT NOT NULL," +
                    "payment_number VARCHAR(255) NOT NULL UNIQUE," +
                    "amount DECIMAL(10, 2) NOT NULL," +
                    "payment_date DATE NOT NULL," +
                    "payment_method VARCHAR(100) NOT NULL," + // e.g., CREDIT_CARD, BANK_TRANSFER, CHECK
                    "status VARCHAR(50) NOT NULL," + // e.g., PENDING, COMPLETED, FAILED
                    "transaction_id VARCHAR(255)," +
                    "created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP()," +
                    "updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP()," +
                    "FOREIGN KEY (policy_id) REFERENCES policies(id) ON DELETE CASCADE," +
                    "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE" +
                    ")");
            logger.debug("Payments table created or already exists.");
        }
    }
    
    /**
     * Inserts initial data into the tables.
     * @param conn The database connection.
     * @throws SQLException If a database access error occurs.
     */
    private static void insertInitialData(Connection conn) throws SQLException {
        logger.debug("Inserting initial data");
        
        // Hash passwords for initial users
        String adminPasswordHash = BCrypt.hashpw("AdminPass123!", BCrypt.gensalt());
        String demoPasswordHash = BCrypt.hashpw("DemoPass123!", BCrypt.gensalt());

        // Current timestamp
        Timestamp now = new Timestamp(System.currentTimeMillis());

        // Initial Admin User
        String adminSql = "MERGE INTO users (id, username, password_hash, email, first_name, last_name, date_of_birth, role, created_at, updated_at) " +
                          "KEY(username) " + // Ensures username is unique, updates if exists
                          "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(adminSql)) {
            pstmt.setInt(1, 1); // Explicit ID for admin
            pstmt.setString(2, "admin");
            pstmt.setString(3, adminPasswordHash);
            pstmt.setString(4, "admin@healthinsurance.com");
            pstmt.setString(5, "System");
            pstmt.setString(6, "Administrator");
            pstmt.setDate(7, java.sql.Date.valueOf(LocalDate.of(1980, 1, 1)));
            pstmt.setString(8, "ADMIN");
            pstmt.setTimestamp(9, now);
            pstmt.setTimestamp(10, now);
            pstmt.executeUpdate();
            logger.debug("Admin user merged.");
        }

        // Initial Demo User
        String demoSql = "MERGE INTO users (id, username, password_hash, email, first_name, last_name, date_of_birth, role, created_at, updated_at) " +
                         "KEY(username) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(demoSql)) {
            pstmt.setInt(1, 2); // Explicit ID for demo user
            pstmt.setString(2, "demo");
            pstmt.setString(3, demoPasswordHash);
            pstmt.setString(4, "demo@healthinsurance.com");
            pstmt.setString(5, "Demo");
            pstmt.setString(6, "User");
            pstmt.setDate(7, java.sql.Date.valueOf(LocalDate.of(1990, 5, 15)));
            pstmt.setString(8, "CUSTOMER");
            pstmt.setTimestamp(9, now);
            pstmt.setTimestamp(10, now);
            pstmt.executeUpdate();
            logger.debug("Demo user merged.");
        }

        // Sample Policy for Demo User
        String policySql = "MERGE INTO policies (id, policy_number, user_id, policy_type, coverage_level, premium_amount, deductible_amount, coverage_limit, start_date, end_date, status, created_at, updated_at) " +
                           "KEY(policy_number) " +
                           "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(policySql)) {
            pstmt.setInt(1, 1); // Explicit ID for sample policy
            pstmt.setString(2, "POL-20230101-00001");
            pstmt.setInt(3, 2); // Belongs to demo user (ID 2)
            pstmt.setString(4, "Health");
            pstmt.setString(5, "Premium");
            pstmt.setDouble(6, 250.00);
            pstmt.setDouble(7, 1000.00);
            pstmt.setDouble(8, 50000.00);
            pstmt.setDate(9, java.sql.Date.valueOf(LocalDate.now().minusYears(1)));
            pstmt.setDate(10, java.sql.Date.valueOf(LocalDate.now().plusYears(1)));
            pstmt.setString(11, "ACTIVE");
            pstmt.setTimestamp(12, now);
            pstmt.setTimestamp(13, now);
            pstmt.executeUpdate();
            logger.debug("Sample policy merged.");
        }

        // Sample Claim for Demo User's Policy
        String claimSql = "MERGE INTO claims (id, claim_number, policy_id, user_id, service_date, provider_name, diagnosis_code, procedure_code, claim_amount, status, submission_date, created_at, updated_at) " +
                          "KEY(claim_number) " +
                          "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(claimSql)) {
            pstmt.setInt(1, 1); // Explicit ID for sample claim
            pstmt.setString(2, "CLM-20230115-00001");
            pstmt.setInt(3, 1); // Belongs to sample policy (ID 1)
            pstmt.setInt(4, 2); // Belongs to demo user (ID 2)
            pstmt.setDate(5, java.sql.Date.valueOf(LocalDate.now().minusMonths(1)));
            pstmt.setString(6, "City General Hospital");
            pstmt.setString(7, "J20.9"); // Acute bronchitis, unspecified
            pstmt.setString(8, "99283"); // Emergency department visit
            pstmt.setDouble(9, 350.00);
            pstmt.setString(10, "SUBMITTED");
            pstmt.setDate(11, java.sql.Date.valueOf(LocalDate.now().minusDays(10)));
            pstmt.setTimestamp(12, now);
            pstmt.setTimestamp(13, now);
            pstmt.executeUpdate();
            logger.debug("Sample claim merged.");
        }
        logger.debug("Initial data inserted successfully.");
    }

    /**
     * Resets the auto-increment sequence for the ID column of a given table.
     * This is necessary if initial data with explicit IDs has been inserted.
     * @param conn The database connection.
     * @param tableName The name of the table (e.g., "users", "policies").
     * @throws SQLException If a database access error occurs.
     */
    private static void resetIdSequence(Connection conn, String tableName) throws SQLException {
        String maxIdSql = "SELECT MAX(id) FROM " + tableName;
        long maxId = 0;
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(maxIdSql)) {
            if (rs.next()) {
                // Get the max ID. If the table is empty or MAX(id) is NULL, rs.getLong(1) will return 0 if wasNull is true.
                maxId = rs.getLong(1);
                if (rs.wasNull()) { // Handle case where table is empty or all IDs are null (though ID is PK)
                    maxId = 0;
                }
            }
        }

        long restartWith = maxId + 1;
        // In H2, ALTER TABLE ... ALTER COLUMN ... RESTART WITH is used for IDENTITY columns.
        // For AUTO_INCREMENT, the syntax might be slightly different or it might adjust automatically
        // with MERGE. However, explicitly setting it ensures correctness.
        // The H2 documentation confirms RESTART WITH is the correct syntax for IDENTITY / AUTO_INCREMENT.
        String alterTableSql = "ALTER TABLE " + tableName + " ALTER COLUMN id RESTART WITH " + restartWith;
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(alterTableSql);
            logger.debug("Reset auto_increment sequence for table {} to start with {}", tableName, restartWith);
        }
    }
}
