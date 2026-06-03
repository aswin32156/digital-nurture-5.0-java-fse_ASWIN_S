import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class BasicJDBCConnection {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:test.db";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY, name TEXT, grade TEXT)");

            stmt.executeUpdate("INSERT OR IGNORE INTO students VALUES (1, 'Alice', 'A')");
            stmt.executeUpdate("INSERT OR IGNORE INTO students VALUES (2, 'Bob', 'B')");
            stmt.executeUpdate("INSERT OR IGNORE INTO students VALUES (3, 'Charlie', 'A')");

            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Grade: " + rs.getString("grade"));
            }
        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
