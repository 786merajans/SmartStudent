import java.sql.SQLException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static StudentDAO dao = new StudentDAO();
    private static AdminService adminService = new AdminService();
    public static void main(String[] args) throws SQLException {
        System.out.println("=== SmartStudent Management System ===");
        System.out.print("Enter username: ");
        String user = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        if (adminService.login(user, pass)) {
            System.out.println("Login successful!");
            while (true) {
                System.out.println("1. Add Student\n2. View Students\n3. Update Student\n4. Delete Student\n5. Search Student\n6. Exit");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1: /* call addStudent */ break;
                    case 2: /* call getAllStudents */ break;
                    // Implement other cases
                    case 6: System.exit(0);
                }
            }
        } else {
            System.out.println("Invalid credentials!");
        }
    }
}