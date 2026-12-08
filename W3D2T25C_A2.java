import java.sql.*;
import java.util.Scanner;

class Task3
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/student_db",
            "root",
            "bharath66143"
        );

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        String sql = "SELECT * FROM students WHERE student_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next())
        {
            System.out.println("Student Found");
            System.out.println("--------------------------");

            System.out.println("Student ID: " + rs.getInt("student_id"));
            System.out.println("Name: " + rs.getString("student_name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Marks: " + rs.getDouble("marks"));
        }
        else
        {
            System.out.println("Student Not Found");
        }

        con.close();
        sc.close();
    }
}