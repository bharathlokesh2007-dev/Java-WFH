import java.sql.*;
import java.util.Scanner;

class main
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/inventory_db",
            "root",
            "your_password"
        );

        System.out.print("Enter Product ID to Delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM products WHERE product_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int result = ps.executeUpdate();

        System.out.println("Affected Rows: " + result);

        if(result > 0)
        {
            System.out.println("Product Deleted Successfully");
        }
        else
        {
            System.out.println("Product Not Found");
        }

        System.out.println("\nRemaining Product Records");
        System.out.println("--------------------------------");

        String query = "SELECT * FROM products";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        while(rs.next())
        {
            System.out.println("Product ID: " + rs.getInt("product_id"));
            System.out.println("Product Name: " + rs.getString("product_name"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Price: " + rs.getDouble("price"));
            System.out.println("Quantity: " + rs.getInt("quantity"));

            System.out.println("--------------------------------");
        }

        con.close();
        sc.close();
    }
}