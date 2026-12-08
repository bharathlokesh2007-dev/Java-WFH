import java.sql.*;
import java.util.Scanner;

class Task10
{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception
    {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/vehicle_db",
            "root",
            "bharath66143"
        );

        while(true)
        {
            System.out.println("\nVEHICLE SERVICE MANAGEMENT");
            System.out.println("1. Register Service");
            System.out.println("2. Display All Services");
            System.out.println("3. Search by Vehicle Number");
            System.out.println("4. Update Service Status");
            System.out.println("5. Update Service Charges");
            System.out.println("6. Delete Completed Services");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    registerService(con);
                    break;

                case 2:
                    displayServices(con);
                    break;

                case 3:
                    searchService(con);
                    break;

                case 4:
                    updateStatus(con);
                    break;

                case 5:
                    updateCharges(con);
                    break;

                case 6:
                    deleteCompletedServices(con);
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

    static void registerService(Connection con) throws Exception
    {
        String sql = "INSERT INTO vehicle_services(customer_name, vehicle_number, vehicle_model, service_type, service_charge, service_status) VALUES(?,?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Vehicle Model: ");
        String model = sc.nextLine();

        System.out.print("Enter Service Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Service Charge: ");
        double charge = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter Service Status: ");
        String status = sc.nextLine();

        ps.setString(1, name);
        ps.setString(2, number);
        ps.setString(3, model);
        ps.setString(4, type);
        ps.setDouble(5, charge);
        ps.setString(6, status);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Service Registered Successfully");
        }
    }

    static void displayServices(Connection con) throws Exception
    {
        String sql = "SELECT * FROM vehicle_services";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while(rs.next())
        {
            System.out.println("\nService ID: " + rs.getInt("service_id"));
            System.out.println("Customer Name: " + rs.getString("customer_name"));
            System.out.println("Vehicle Number: " + rs.getString("vehicle_number"));
            System.out.println("Vehicle Model: " + rs.getString("vehicle_model"));
            System.out.println("Service Type: " + rs.getString("service_type"));
            System.out.println("Service Charge: " + rs.getDouble("service_charge"));
            System.out.println("Service Status: " + rs.getString("service_status"));
        }
    }

    static void searchService(Connection con) throws Exception
    {
        sc.nextLine();

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        String sql = "SELECT * FROM vehicle_services WHERE vehicle_number = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, number);

        ResultSet rs = ps.executeQuery();

        if(rs.next())
        {
            System.out.println("\nService Record Found");
            System.out.println("Service ID: " + rs.getInt("service_id"));
            System.out.println("Customer Name: " + rs.getString("customer_name"));
            System.out.println("Vehicle Number: " + rs.getString("vehicle_number"));
            System.out.println("Vehicle Model: " + rs.getString("vehicle_model"));
            System.out.println("Service Type: " + rs.getString("service_type"));
            System.out.println("Service Charge: " + rs.getDouble("service_charge"));
            System.out.println("Service Status: " + rs.getString("service_status"));
        }
        else
        {
            System.out.println("Vehicle Service Record Not Found");
        }
    }

    static void updateStatus(Connection con) throws Exception
    {
        System.out.print("Enter Service ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter New Service Status: ");
        String status = sc.nextLine();

        String sql = "UPDATE vehicle_services SET service_status = ? WHERE service_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, status);
        ps.setInt(2, id);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Service Status Updated Successfully");
        }
        else
        {
            System.out.println("Service Record Not Found");
        }
    }

    static void updateCharges(Connection con) throws Exception
    {
        System.out.print("Enter Service ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Service Charge: ");
        double charge = sc.nextDouble();

        String sql = "UPDATE vehicle_services SET service_charge = ? WHERE service_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, charge);
        ps.setInt(2, id);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Service Charge Updated Successfully");
        }
        else
        {
            System.out.println("Service Record Not Found");
        }
    }

    static void deleteCompletedServices(Connection con) throws Exception
    {
        String sql = "DELETE FROM vehicle_services WHERE service_status = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, "COMPLETED");

        int result = ps.executeUpdate();

        System.out.println("Number of Completed Services Deleted: " + result);

        if(result > 0)
        {
            System.out.println("Completed Services Deleted Successfully");
        }
        else
        {
            System.out.println("No Completed Services Found");
        }
    }
}