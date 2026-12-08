import java.sql.*;
import java.util.Scanner;

class main
{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception
    {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/course_db",
            "root",
            "bharath66143"
        );

        while(true)
        {
            System.out.println("\nONLINE COURSE ENROLLMENT");
            System.out.println("1. Insert Enrollment");
            System.out.println("2. Display All Enrollments");
            System.out.println("3. Search Enrollment by Email");
            System.out.println("4. Update Amount Paid");
            System.out.println("5. Delete Enrollment");
            System.out.println("6. Display Pending Fees");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    insertEnrollment(con);
                    break;

                case 2:
                    displayEnrollments(con);
                    break;

                case 3:
                    searchEnrollment(con);
                    break;

                case 4:
                    updatePayment(con);
                    break;

                case 5:
                    deleteEnrollment(con);
                    break;

                case 6:
                    displayPendingFees(con);
                    break;

                case 7:
                    con.close();
                    sc.close();
                    System.out.println("Program Closed");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void insertEnrollment(Connection con) throws Exception
    {
        String sql = "INSERT INTO enrollments(student_name, email, course_name, course_fee, amount_paid, status) VALUES(?,?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Course Name: ");
        String course = sc.nextLine();

        System.out.print("Enter Course Fee: ");
        double fee = sc.nextDouble();

        System.out.print("Enter Amount Paid: ");
        double paid = sc.nextDouble();

        String status;

        if(paid >= fee)
        {
            status = "COMPLETED";
        }
        else
        {
            status = "PENDING";
        }

        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, course);
        ps.setDouble(4, fee);
        ps.setDouble(5, paid);
        ps.setString(6, status);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Enrollment Inserted Successfully");
        }
    }

    static void displayEnrollments(Connection con) throws Exception
    {
        String sql = "SELECT * FROM enrollments";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while(rs.next())
        {
            System.out.println("\nEnrollment ID: " + rs.getInt("enrollment_id"));
            System.out.println("Student Name: " + rs.getString("student_name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Course Name: " + rs.getString("course_name"));
            System.out.println("Course Fee: " + rs.getDouble("course_fee"));
            System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
            System.out.println("Status: " + rs.getString("status"));
        }
    }

    static void searchEnrollment(Connection con) throws Exception
    {
        sc.nextLine();

        System.out.print("Enter Student Email: ");
        String email = sc.nextLine();

        String sql = "SELECT * FROM enrollments WHERE email = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, email);

        ResultSet rs = ps.executeQuery();

        if(rs.next())
        {
            System.out.println("\nEnrollment Found");
            System.out.println("Enrollment ID: " + rs.getInt("enrollment_id"));
            System.out.println("Student Name: " + rs.getString("student_name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Course Name: " + rs.getString("course_name"));
            System.out.println("Course Fee: " + rs.getDouble("course_fee"));
            System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
            System.out.println("Status: " + rs.getString("status"));
        }
        else
        {
            System.out.println("Enrollment Not Found");
        }
    }

    static void updatePayment(Connection con) throws Exception
    {
        System.out.print("Enter Enrollment ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Amount Paid: ");
        double paid = sc.nextDouble();

        String sql = "UPDATE enrollments SET amount_paid = ?, status = CASE WHEN ? >= course_fee THEN 'COMPLETED' ELSE 'PENDING' END WHERE enrollment_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, paid);
        ps.setDouble(2, paid);
        ps.setInt(3, id);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Payment Updated Successfully");
        }
        else
        {
            System.out.println("Enrollment Not Found");
        }
    }

    static void deleteEnrollment(Connection con) throws Exception
    {
        System.out.print("Enter Enrollment ID: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM enrollments WHERE enrollment_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Enrollment Deleted Successfully");
        }
        else
        {
            System.out.println("Enrollment Not Found");
        }
    }

    static void displayPendingFees(Connection con) throws Exception
    {
        String sql = "SELECT * FROM enrollments WHERE amount_paid < course_fee";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        boolean found = false;

        System.out.println("\nSTUDENTS WITH PENDING FEES");

        while(rs.next())
        {
            found = true;

            System.out.println("\nStudent Name: " + rs.getString("student_name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Course Name: " + rs.getString("course_name"));
            System.out.println("Course Fee: " + rs.getDouble("course_fee"));
            System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
            System.out.println("Pending Amount: " +
                (rs.getDouble("course_fee") - rs.getDouble("amount_paid")));
        }

        if(!found)
        {
            System.out.println("No Pending Fees");
        }
    }
}