import java.sql.*;
import java.util.*;

class CombinedJDBC
{
    static Scanner sc = new Scanner(System.in);

    static String url = "jdbc:mysql://localhost:3306/";
    static String username = "root";
    static String password = "your_password";

    public static void main(String[] args)
    {
        try
        {
            Connection con = DriverManager.getConnection(url, username, password);

            while(true)
            {
                System.out.println("\n===== COMBINED JDBC APPLICATION =====");
                System.out.println("1. Employee Operations");
                System.out.println("2. Student Performance Analysis");
                System.out.println("3. Product Inventory Analysis");
                System.out.println("4. Batch Insert Employees");
                System.out.println("5. Bank Money Transfer");
                System.out.println("6. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch(choice)
                {
                    case 1:
                        employeeOperations(con);
                        break;

                    case 2:
                        studentAnalysis(con);
                        break;

                    case 3:
                        productAnalysis(con);
                        break;

                    case 4:
                        batchInsertEmployees(con);
                        break;

                    case 5:
                        transferMoney(con);
                        break;

                    case 6:
                        con.close();
                        sc.close();
                        System.out.println("Application Closed");
                        return;

                    default:
                        System.out.println("Invalid Choice");
                }
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    // TASK 11 - EMPLOYEE OPERATIONS

    static void employeeOperations(Connection con) throws SQLException
    {
        while(true)
        {
            System.out.println("\n===== EMPLOYEE OPERATIONS =====");
            System.out.println("1. Display by Department");
            System.out.println("2. Salary Above 40000");
            System.out.println("3. Salary Between 30000 and 60000");
            System.out.println("4. Sort Employees by Salary");
            System.out.println("5. Top 5 Highest Paid Employees");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            String query = "";

            switch(ch)
            {
                case 1:
                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    query = "SELECT * FROM company_db.employees WHERE department = ?";

                    try(PreparedStatement ps = con.prepareStatement(query))
                    {
                        ps.setString(1, department);
                        displayEmployees(ps);
                    }
                    break;

                case 2:
                    query = "SELECT * FROM company_db.employees WHERE salary > ?";

                    try(PreparedStatement ps = con.prepareStatement(query))
                    {
                        ps.setDouble(1, 40000);
                        displayEmployees(ps);
                    }
                    break;

                case 3:
                    query = "SELECT * FROM company_db.employees WHERE salary BETWEEN ? AND ?";

                    try(PreparedStatement ps = con.prepareStatement(query))
                    {
                        ps.setDouble(1, 30000);
                        ps.setDouble(2, 60000);
                        displayEmployees(ps);
                    }
                    break;

                case 4:
                    query = "SELECT * FROM company_db.employees ORDER BY salary ASC";

                    try(PreparedStatement ps = con.prepareStatement(query))
                    {
                        displayEmployees(ps);
                    }
                    break;

                case 5:
                    query = "SELECT * FROM company_db.employees ORDER BY salary DESC LIMIT 5";

                    try(PreparedStatement ps = con.prepareStatement(query))
                    {
                        displayEmployees(ps);
                    }
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void displayEmployees(PreparedStatement ps) throws SQLException
    {
        try(ResultSet rs = ps.executeQuery())
        {
            while(rs.next())
            {
                System.out.println(
                    rs.getInt("employee_id") + " " +
                    rs.getString("employee_name") + " " +
                    rs.getString("designation") + " " +
                    rs.getString("department") + " " +
                    rs.getDouble("salary")
                );
            }
        }
    }

    // TASK 12 - STUDENT PERFORMANCE ANALYSIS

    static void studentAnalysis(Connection con) throws SQLException
    {
        while(true)
        {
            System.out.println("\n===== STUDENT ANALYSIS =====");
            System.out.println("1. Total Students");
            System.out.println("2. Average Marks");
            System.out.println("3. Highest and Lowest Marks");
            System.out.println("4. Students Above Average");
            System.out.println("5. Department-wise Student Count");
            System.out.println("6. Department-wise Average Marks");
            System.out.println("7. Back to Main Menu");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            String query = "";

            switch(ch)
            {
                case 1:
                    query = "SELECT COUNT(*) AS total FROM student_db.students";
                    break;

                case 2:
                    query = "SELECT AVG(marks) AS average FROM student_db.students";
                    break;

                case 3:
                    query = "SELECT MAX(marks) AS highest, MIN(marks) AS lowest FROM student_db.students";
                    break;

                case 4:
                    query = "SELECT * FROM student_db.students WHERE marks > (SELECT AVG(marks) FROM student_db.students)";
                    break;

                case 5:
                    query = "SELECT department, COUNT(*) AS total FROM student_db.students GROUP BY department";
                    break;

                case 6:
                    query = "SELECT department, AVG(marks) AS average FROM student_db.students GROUP BY department";
                    break;

                case 7:
                    return;

                default:
                    System.out.println("Invalid Choice");
                    continue;
            }

            try(PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery())
            {
                while(rs.next())
                {
                    if(ch == 1)
                    {
                        System.out.println("Total Students: " + rs.getInt("total"));
                    }
                    else if(ch == 2)
                    {
                        System.out.println("Average Marks: " + rs.getDouble("average"));
                    }
                    else if(ch == 3)
                    {
                        System.out.println("Highest Marks: " + rs.getDouble("highest"));
                        System.out.println("Lowest Marks: " + rs.getDouble("lowest"));
                    }
                    else if(ch == 4)
                    {
                        System.out.println(
                            rs.getInt("student_id") + " " +
                            rs.getString("student_name") + " " +
                            rs.getString("department") + " " +
                            rs.getDouble("marks")
                        );
                    }
                    else if(ch == 5)
                    {
                        System.out.println(
                            rs.getString("department") + " " +
                            rs.getInt("total")
                        );
                    }
                    else if(ch == 6)
                    {
                        System.out.println(
                            rs.getString("department") + " " +
                            rs.getDouble("average")
                        );
                    }
                }
            }
        }
    }

    // TASK 13 - PRODUCT INVENTORY ANALYSIS

    static void productAnalysis(Connection con) throws SQLException
    {
        while(true)
        {
            System.out.println("\n===== PRODUCT INVENTORY =====");
            System.out.println("1. Products with Quantity Below 10");
            System.out.println("2. Total Inventory Value");
            System.out.println("3. Products by Category");
            System.out.println("4. Most Expensive Product");
            System.out.println("5. Sort Products by Price");
            System.out.println("6. Update Stock Quantity");
            System.out.println("7. Back to Main Menu");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            String query = "";

            switch(ch)
            {
                case 1:
                    query = "SELECT * FROM inventory_db.products WHERE quantity < ?";
                    break;

                case 2:
                    query = "SELECT SUM(price * quantity) AS total FROM inventory_db.products";
                    break;

                case 3:
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    query = "SELECT * FROM inventory_db.products WHERE category = ?";

                    try(PreparedStatement ps = con.prepareStatement(query))
                    {
                        ps.setString(1, category);
                        displayProducts(ps);
                    }
                    continue;

                case 4:
                    query = "SELECT * FROM inventory_db.products ORDER BY price DESC LIMIT 1";
                    break;

                case 5:
                    query = "SELECT * FROM inventory_db.products ORDER BY price ASC";
                    break;

                case 6:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Stock Quantity: ");
                    int quantity = sc.nextInt();

                    query = "UPDATE inventory_db.products SET quantity = quantity + ? WHERE product_id = ?";

                    try(PreparedStatement ps = con.prepareStatement(query))
                    {
                        ps.setInt(1, quantity);
                        ps.setInt(2, id);

                        int rows = ps.executeUpdate();

                        if(rows > 0)
                            System.out.println("Stock Updated Successfully");
                        else
                            System.out.println("Product Not Found");
                    }
                    continue;

                case 7:
                    return;

                default:
                    System.out.println("Invalid Choice");
                    continue;
            }

            try(PreparedStatement ps = con.prepareStatement(query))
            {
                if(ch == 1)
                {
                    ps.setInt(1, 10);
                    displayProducts(ps);
                }
                else if(ch == 2)
                {
                    try(ResultSet rs = ps.executeQuery())
                    {
                        if(rs.next())
                            System.out.println("Total Inventory Value: " + rs.getDouble("total"));
                    }
                }
                else
                {
                    displayProducts(ps);
                }
            }
        }
    }

    static void displayProducts(PreparedStatement ps) throws SQLException
    {
        try(ResultSet rs = ps.executeQuery())
        {
            while(rs.next())
            {
                System.out.println(
                    rs.getInt("product_id") + " " +
                    rs.getString("product_name") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("quantity")
                );
            }
        }
    }

    // TASK 14 - JDBC BATCH INSERTION

    static void batchInsertEmployees(Connection con) throws SQLException
    {
        String query = "INSERT INTO company_db.employees (employee_name, designation, department, salary) VALUES (?, ?, ?, ?)";

        System.out.println("\n===== BATCH EMPLOYEE INSERTION =====");

        try(PreparedStatement ps = con.prepareStatement(query))
        {
            try
            {
                con.setAutoCommit(false);

                for(int i = 1; i <= 10; i++)
                {
                    System.out.println("\nEmployee " + i);

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    ps.setString(1, name);
                    ps.setString(2, designation);
                    ps.setString(3, department);
                    ps.setDouble(4, salary);

                    ps.addBatch();
                }

                int[] results = ps.executeBatch();

                con.commit();

                int count = 0;

                for(int result : results)
                {
                    if(result == Statement.EXECUTE_FAILED)
                        continue;

                    count++;
                }

                System.out.println("Successfully Inserted Employees: " + count);
            }
            catch(BatchUpdateException e)
            {
                con.rollback();
                System.out.println("Batch Insertion Failed");
                System.out.println("Batch results before failure: " + e.getUpdateCounts().length);
                System.out.println("Transaction Rolled Back");
            }
            catch(Exception e)
            {
                con.rollback();
                System.out.println("Error: " + e);
                System.out.println("Transaction Rolled Back");
            }
            finally
            {
                con.setAutoCommit(true);
            }
        }
    }

    // TASK 15 - BANK TRANSACTION MANAGEMENT

    static void transferMoney(Connection con) throws SQLException
    {
        System.out.println("\n===== BANK MONEY TRANSFER =====");

        System.out.print("Enter Sender Account Number: ");
        String sender = sc.nextLine();

        System.out.print("Enter Receiver Account Number: ");
        String receiver = sc.nextLine();

        System.out.print("Enter Transfer Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        if(amount <= 0)
        {
            System.out.println("Invalid Transfer Amount");
            return;
        }

        String checkQuery = "SELECT balance FROM bank_db.accounts WHERE account_number = ? FOR UPDATE";

        String debitQuery = "UPDATE bank_db.accounts SET balance = balance - ? WHERE account_number = ? AND balance >= ?";

        String creditQuery = "UPDATE bank_db.accounts SET balance = balance + ? WHERE account_number = ?";

        try
        {
            con.setAutoCommit(false);

            double senderBalance = -1;
            boolean receiverExists = false;

            try(PreparedStatement ps = con.prepareStatement(checkQuery))
            {
                ps.setString(1, sender);

                try(ResultSet rs = ps.executeQuery())
                {
                    if(rs.next())
                        senderBalance = rs.getDouble("balance");
                }
            }

            try(PreparedStatement ps = con.prepareStatement(checkQuery))
            {
                ps.setString(1, receiver);

                try(ResultSet rs = ps.executeQuery())
                {
                    if(rs.next())
                        receiverExists = true;
                }
            }

            if(senderBalance < 0 || !receiverExists)
            {
                System.out.println("Sender or Receiver Account Not Found");
                con.rollback();
                return;
            }

            if(senderBalance < amount)
            {
                System.out.println("Insufficient Balance");
                con.rollback();
                return;
            }

            int debitRows;

            try(PreparedStatement ps = con.prepareStatement(debitQuery))
            {
                ps.setDouble(1, amount);
                ps.setString(2, sender);
                ps.setDouble(3, amount);

                debitRows = ps.executeUpdate();
            }

            if(debitRows == 0)
            {
                System.out.println("Money Deduction Failed");
                con.rollback();
                return;
            }

            int creditRows;

            try(PreparedStatement ps = con.prepareStatement(creditQuery))
            {
                ps.setDouble(1, amount);
                ps.setString(2, receiver);

                creditRows = ps.executeUpdate();
            }

            if(creditRows == 0)
            {
                System.out.println("Money Addition Failed");
                con.rollback();
                return;
            }

            con.commit();

            System.out.println("Money Transferred Successfully");
            System.out.println("Transferred Amount: " + amount);
        }
        catch(Exception e)
        {
            con.rollback();
            System.out.println("Transaction Failed");
            System.out.println("Rolling Back Transaction");
            System.out.println(e);
        }
        finally
        {
            con.setAutoCommit(true);
        }
    }
}