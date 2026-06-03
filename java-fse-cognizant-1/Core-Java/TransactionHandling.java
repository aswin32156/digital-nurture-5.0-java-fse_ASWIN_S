import java.sql.*;

public class TransactionHandling {

    private static final String URL = "jdbc:sqlite:bank.db";

    public static void setup() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS accounts (" +
                    "id INTEGER PRIMARY KEY, name TEXT, balance REAL)");
            stmt.executeUpdate("INSERT OR IGNORE INTO accounts VALUES (1, 'Alice', 1000.0)");
            stmt.executeUpdate("INSERT OR IGNORE INTO accounts VALUES (2, 'Bob', 500.0)");
        }
    }

    public static void transfer(int fromId, int toId, double amount) {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
            conn.setAutoCommit(false);

            PreparedStatement debitStmt = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance - ? WHERE id = ?");
            debitStmt.setDouble(1, amount);
            debitStmt.setInt(2, fromId);
            debitStmt.executeUpdate();

            PreparedStatement creditStmt = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance + ? WHERE id = ?");
            creditStmt.setDouble(1, amount);
            creditStmt.setInt(2, toId);
            creditStmt.executeUpdate();

            conn.commit();
            System.out.println("Transfer of $" + amount + " completed successfully.");
        } catch (SQLException e) {
            System.out.println("Transfer failed: " + e.getMessage());
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Transaction rolled back.");
                } catch (SQLException ex) {
                    System.out.println("Rollback failed: " + ex.getMessage());
                }
            }
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.out.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }

    public static void displayBalances() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM accounts")) {
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Balance: $" + rs.getDouble("balance"));
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        setup();

        System.out.println("Before transfer:");
        displayBalances();

        System.out.println();
        transfer(1, 2, 200.0);

        System.out.println("\nAfter transfer:");
        displayBalances();
    }
}
