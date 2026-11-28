import java.sql.*;
import java.util.Scanner;

public class Que9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Database connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "My_password"
            );

            // Accept student details
            System.out.print("Enter GRNO: ");
            int grno = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            // PreparedStatement
            String query = "INSERT INTO Student VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, grno);
            ps.setString(2, name);
            ps.setInt(3, marks);

            // Insert record
            int rows = ps.executeUpdate();

            System.out.println("Records inserted: " + rows);

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}