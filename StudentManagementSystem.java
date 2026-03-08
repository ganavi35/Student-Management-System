import java.sql.*;
import java.util.Scanner;

public class StudentManagementSystem {

    static final String url = "jdbc:mysql://localhost:3306/studentdb";
    static final String user = "root";
    static final String password = "root";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            while (true) {

                System.out.println("\n--- Student Management System ---");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        addStudent(con);
                        break;

                    case 2:
                        viewStudents(con);
                        break;

                    case 3:
                        updateStudent(con);
                        break;

                    case 4:
                        deleteStudent(con);
                        break;

                    case 5:
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addStudent(Connection con) throws SQLException {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        String query = "INSERT INTO students(name,email,course) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, course);

        ps.executeUpdate();

        System.out.println("Student Added Successfully");
    }

    static void viewStudents(Connection con) throws SQLException {

        String query = "SELECT * FROM students";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\nID | Name | Email | Course");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("email") + " | " +
                    rs.getString("course"));
        }
    }

    static void updateStudent(Connection con) throws SQLException {

        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new name: ");
        String name = sc.nextLine();

        String query = "UPDATE students SET name=? WHERE id=?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setInt(2, id);

        ps.executeUpdate();

        System.out.println("Student Updated Successfully");
    }

    static void deleteStudent(Connection con) throws SQLException {

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        String query = "DELETE FROM students WHERE id=?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ps.executeUpdate();

        System.out.println("Student Deleted Successfully");
    }
}