import java.sql.*;
import java.util.Scanner;

class Task1
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/student_db",
            "root",
            "bharath66143"
        );

        String sql = "INSERT INTO students(student_name,email,department,marks) VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        for(int i = 1; i <= 5; i++)
        {
            System.out.println("Enter Student Details");

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();
            sc.nextLine();

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, department);
            ps.setDouble(4, marks);

            int result = ps.executeUpdate();

            if(result > 0)
            {
                System.out.println("Student Inserted Successfully");
            }
            else
            {
                System.out.println("Insertion Failed");
            }
        }

        con.close();
        sc.close();
    }
}