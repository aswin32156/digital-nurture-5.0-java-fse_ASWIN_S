import java.sql.*;
import java.util.Scanner;

public class StudentDAO {

    private static final String URL = "jdbc:sqlite:school.db";

    public static void createTable() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY, name TEXT, grade TEXT)");
        }
    }

    public static void insertStudent(int id, String name, String grade) throws SQLException {
        String sql = "INSERT INTO students VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, grade);
            pstmt.executeUpdate();
            System.out.println("Student inserted successfully.");
        }
    }

    public static void updateStudent(int id, String name, String grade) throws SQLException {
        String sql = "UPDATE students SET name = ?, grade = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, grade);
            pstmt.setInt(3, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Student updated successfully.");
            } else {
                System.out.println("No student found with ID " + id);
            }
        }
    }

    public static void displayAll() throws SQLException {
        String sql = "SELECT * FROM students";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("Students:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Grade: " + rs.getString("grade"));
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        createTable();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter grade: ");
        String grade = scanner.nextLine();
        insertStudent(id, name, grade);

        System.out.println();
        displayAll();

        System.out.println("\n--- Update Example ---");
        System.out.print("Enter student ID to update: ");
        int updateId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter new name: ");
        String newName = scanner.nextLine();
        System.out.print("Enter new grade: ");
        String newGrade = scanner.nextLine();
        updateStudent(updateId, newName, newGrade);

        displayAll();
        scanner.close();
    }
}
