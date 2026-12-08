import java.sql.*;
import java.util.Scanner;

class main
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/company_db",
            "root",
            "bharath66143"
        );

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Salary: ");
        double salary = sc.nextDouble();

        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Salary Updated Successfully");
        }
        else
        {
            System.out.println("Employee Not Found");
        }

        con.close();
        sc.close();
    }
}