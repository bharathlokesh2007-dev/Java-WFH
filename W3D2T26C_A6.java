import java.sql.*;
import java.util.Scanner;

class main
{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception
    {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/hospital_db",
            "root",
            "bharath66143"
        );

        while(true)
        {
            System.out.println("\nHOSPITAL PATIENT MANAGEMENT");
            System.out.println("1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Update Doctor and Fee");
            System.out.println("5. Delete Patient");
            System.out.println("6. Search Patients by Doctor");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    insertPatient(con);
                    break;

                case 2:
                    displayPatients(con);
                    break;

                case 3:
                    searchPatient(con);
                    break;

                case 4:
                    updatePatient(con);
                    break;

                case 5:
                    deletePatient(con);
                    break;

                case 6:
                    searchByDoctor(con);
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

    static void insertPatient(Connection con) throws Exception
    {
        String sql = "INSERT INTO patients(patient_name, age, disease, doctor_name, consultation_fee) VALUES(?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        System.out.print("Enter Consultation Fee: ");
        double fee = sc.nextDouble();

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, disease);
        ps.setString(4, doctor);
        ps.setDouble(5, fee);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Patient Registered Successfully");
        }
    }

    static void displayPatients(Connection con) throws Exception
    {
        String sql = "SELECT * FROM patients";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while(rs.next())
        {
            System.out.println("\nPatient ID: " + rs.getInt("patient_id"));
            System.out.println("Patient Name: " + rs.getString("patient_name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Disease: " + rs.getString("disease"));
            System.out.println("Doctor Name: " + rs.getString("doctor_name"));
            System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
        }
    }

    static void searchPatient(Connection con) throws Exception
    {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        String sql = "SELECT * FROM patients WHERE patient_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next())
        {
            System.out.println("\nPatient Found");
            System.out.println("Patient ID: " + rs.getInt("patient_id"));
            System.out.println("Patient Name: " + rs.getString("patient_name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Disease: " + rs.getString("disease"));
            System.out.println("Doctor Name: " + rs.getString("doctor_name"));
            System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
        }
        else
        {
            System.out.println("Patient Not Found");
        }
    }

    static void updatePatient(Connection con) throws Exception
    {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter New Doctor Name: ");
        String doctor = sc.nextLine();

        System.out.print("Enter New Consultation Fee: ");
        double fee = sc.nextDouble();

        String sql = "UPDATE patients SET doctor_name = ?, consultation_fee = ? WHERE patient_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, doctor);
        ps.setDouble(2, fee);
        ps.setInt(3, id);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Patient Details Updated Successfully");
        }
        else
        {
            System.out.println("Patient Not Found");
        }
    }

    static void deletePatient(Connection con) throws Exception
    {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM patients WHERE patient_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int result = ps.executeUpdate();

        if(result > 0)
        {
            System.out.println("Patient Deleted Successfully");
        }
        else
        {
            System.out.println("Patient Not Found");
        }
    }

    static void searchByDoctor(Connection con) throws Exception
    {
        sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        String sql = "SELECT * FROM patients WHERE doctor_name = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, doctor);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while(rs.next())
        {
            found = true;

            System.out.println("\nPatient ID: " + rs.getInt("patient_id"));
            System.out.println("Patient Name: " + rs.getString("patient_name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Disease: " + rs.getString("disease"));
            System.out.println("Doctor Name: " + rs.getString("doctor_name"));
            System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
        }

        if(!found)
        {
            System.out.println("No Patients Found for this Doctor");
        }
    }
}