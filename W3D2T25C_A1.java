import java.sql.*;

class main
{
    public static void main(String[] args) throws Exception
    {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/company_db",
            "root",
            "bharath66143"
        );

        Statement st = con.createStatement();

        String sql = "SELECT * FROM employees";

        ResultSet rs = st.executeQuery(sql);

        System.out.println("Employee Details");
        System.out.println("-----------------------------------------------");

        while(rs.next())
        {
            System.out.println("Employee ID: " + rs.getInt("employee_id"));
            System.out.println("Name: " + rs.getString("employee_name"));
            System.out.println("Designation: " + rs.getString("designation"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Salary: " + rs.getDouble("salary"));

            System.out.println("-----------------------------------------------");
        }

        con.close();
    }
}