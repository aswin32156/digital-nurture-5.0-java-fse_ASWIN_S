import java.util.HashMap;
import java.util.Scanner;

public class HashMapExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<Integer, String> students = new HashMap<>();

        System.out.println("Add student entries (ID and Name). Enter -1 for ID to stop.");

        while (true) {
            System.out.print("Enter student ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            if (id == -1) break;

            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            students.put(id, name);
        }

        System.out.print("\nEnter an ID to look up: ");
        int searchId = scanner.nextInt();

        if (students.containsKey(searchId)) {
            System.out.println("Student with ID " + searchId + ": " + students.get(searchId));
        } else {
            System.out.println("No student found with ID " + searchId);
        }
        scanner.close();
    }
}
