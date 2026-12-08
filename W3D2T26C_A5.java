import java.sql.*;
import java.util.Scanner;

class main
{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception
    {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_db",
            "root",
            "bharath66143"
        );

        while(true)
        {
            System.out.println("\nLIBRARY BOOK MANAGEMENT");
            System.out.println("1. Insert Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Display Available Books");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    insertBook(con);
                    break;

                case 2:
                    displayBooks(con);
                    break;

                case 3:
                    searchBook(con);
                    break;

                case 4:
                    updateBook(con);
                    break;

                case 5:
                    deleteBook(con);
                    break;

                case 6:
                    displayAvailableBooks(con);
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

    static void insertBook(Connection con) throws Exception
    {
        String sql = "INSERT INTO books(book_name, author, price, available_copies) VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Available Copies: ");
        int copies = sc.nextInt();

        ps.setString(1, name);
        ps.setString(2, author);
        ps.setDouble(3, price);
        ps.setInt(4, copies);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Book Inserted Successfully");
        }
    }

    static void displayBooks(Connection con) throws Exception
    {
        String sql = "SELECT * FROM books";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while(rs.next())
        {
            System.out.println("\nBook ID: " + rs.getInt("book_id"));
            System.out.println("Book Name: " + rs.getString("book_name"));
            System.out.println("Author: " + rs.getString("author"));
            System.out.println("Price: " + rs.getDouble("price"));
            System.out.println("Available Copies: " + rs.getInt("available_copies"));
        }
    }

    static void searchBook(Connection con) throws Exception
    {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        String sql = "SELECT * FROM books WHERE book_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next())
        {
            System.out.println("Book Found");
            System.out.println("Book ID: " + rs.getInt("book_id"));
            System.out.println("Book Name: " + rs.getString("book_name"));
            System.out.println("Author: " + rs.getString("author"));
            System.out.println("Price: " + rs.getDouble("price"));
            System.out.println("Available Copies: " + rs.getInt("available_copies"));
        }
        else
        {
            System.out.println("Book Not Found");
        }
    }

    static void updateBook(Connection con) throws Exception
    {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter New Available Copies: ");
        int copies = sc.nextInt();

        String sql = "UPDATE books SET price = ?, available_copies = ? WHERE book_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, price);
        ps.setInt(2, copies);
        ps.setInt(3, id);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Book Updated Successfully");
        }
        else
        {
            System.out.println("Book Not Found");
        }
    }

    static void deleteBook(Connection con) throws Exception
    {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM books WHERE book_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Book Deleted Successfully");
        }
        else
        {
            System.out.println("Book Not Found");
        }
    }

    static void displayAvailableBooks(Connection con) throws Exception
    {
        String sql = "SELECT * FROM books WHERE available_copies > 0";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        System.out.println("\nAVAILABLE BOOKS");

        while(rs.next())
        {
            System.out.println("\nBook ID: " + rs.getInt("book_id"));
            System.out.println("Book Name: " + rs.getString("book_name"));
            System.out.println("Author: " + rs.getString("author"));
            System.out.println("Price: " + rs.getDouble("price"));
            System.out.println("Available Copies: " + rs.getInt("available_copies"));
        }
    }
}