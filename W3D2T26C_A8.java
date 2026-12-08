import java.sql.*;
import java.util.Scanner;

class Task8
{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception
    {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/bank_db",
            "root",
            "your_password"
        );

        while(true)
        {
            System.out.println("\nBANKING TRANSACTION MANAGEMENT");
            System.out.println("1. Create Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    createAccount(con);
                    break;

                case 2:
                    displayAccounts(con);
                    break;

                case 3:
                    searchAccount(con);
                    break;

                case 4:
                    deposit(con);
                    break;

                case 5:
                    withdraw(con);
                    break;

                case 6:
                    con.close();
                    sc.close();
                    System.out.println("Program Closed");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void createAccount(Connection con) throws Exception
    {
        String sql = "INSERT INTO accounts(account_holder, account_number, balance) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        ps.setString(1, name);
        ps.setString(2, number);
        ps.setBigDecimal(3, new java.math.BigDecimal(balance));

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Account Created Successfully");
        }
    }

    static void displayAccounts(Connection con) throws Exception
    {
        String sql = "SELECT * FROM accounts";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while(rs.next())
        {
            System.out.println("\nAccount ID: " + rs.getInt("account_id"));
            System.out.println("Account Holder: " + rs.getString("account_holder"));
            System.out.println("Account Number: " + rs.getString("account_number"));
            System.out.println("Balance: " + rs.getBigDecimal("balance"));
        }
    }

    static void searchAccount(Connection con) throws Exception
    {
        sc.nextLine();

        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();

        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, number);

        ResultSet rs = ps.executeQuery();

        if(rs.next())
        {
            System.out.println("\nAccount Found");
            System.out.println("Account ID: " + rs.getInt("account_id"));
            System.out.println("Account Holder: " + rs.getString("account_holder"));
            System.out.println("Account Number: " + rs.getString("account_number"));
            System.out.println("Balance: " + rs.getBigDecimal("balance"));
        }
        else
        {
            System.out.println("Account Not Found");
        }
    }

    static void deposit(Connection con) throws Exception
    {
        sc.nextLine();

        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Deposit Amount: ");
        double amount = sc.nextDouble();

        if(amount <= 0)
        {
            System.out.println("Enter a Valid Amount");
            return;
        }

        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setBigDecimal(1, new java.math.BigDecimal(amount));
        ps.setString(2, number);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Money Deposited Successfully");
        }
        else
        {
            System.out.println("Account Not Found");
        }
    }

    static void withdraw(Connection con) throws Exception
    {
        sc.nextLine();

        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Withdrawal Amount: ");
        double amount = sc.nextDouble();

        if(amount <= 0)
        {
            System.out.println("Enter a Valid Amount");
            return;
        }

        String sql = "UPDATE accounts SET balance = balance - ? WHERE account_number = ? AND balance >= ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setBigDecimal(1, new java.math.BigDecimal(amount));
        ps.setString(2, number);
        ps.setBigDecimal(3, new java.math.BigDecimal(amount));

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Money Withdrawn Successfully");
        }
        else
        {
            System.out.println("Account Not Found or Insufficient Balance");
        }
    }
}