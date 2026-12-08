import java.sql.*;
import java.util.*;
import java.math.BigDecimal;

// DATABASE CONNECTION

class DBConnection
{
    static String url = "jdbc:mysql://localhost:3306/";
    static String username = "root";
    static String password = "bharath66143";

    public static Connection getConnection() throws SQLException
    {
        return DriverManager.getConnection(
            url + "training_institute_db",
            username,
            password
        );
    }

    public static void createDatabase() throws SQLException
    {
        try(Connection con = DriverManager.getConnection(url, username, password);
            Statement st = con.createStatement())
        {
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS training_institute_db");
        }
    }

    public static void createTables() throws SQLException
    {
        String students = "CREATE TABLE IF NOT EXISTS students (" +
                "student_id INT PRIMARY KEY AUTO_INCREMENT," +
                "student_name VARCHAR(100)," +
                "email VARCHAR(100) UNIQUE," +
                "phone VARCHAR(15)," +
                "department VARCHAR(50))";

        String courses = "CREATE TABLE IF NOT EXISTS courses (" +
                "course_id INT PRIMARY KEY AUTO_INCREMENT," +
                "course_name VARCHAR(100)," +
                "course_fee DECIMAL(10,2)," +
                "duration INT)";

        String enrollments = "CREATE TABLE IF NOT EXISTS enrollments (" +
                "enrollment_id INT PRIMARY KEY AUTO_INCREMENT," +
                "student_id INT," +
                "course_id INT," +
                "amount_paid DECIMAL(10,2)," +
                "enrollment_status VARCHAR(30)," +
                "FOREIGN KEY(student_id) REFERENCES students(student_id) ON DELETE RESTRICT," +
                "FOREIGN KEY(course_id) REFERENCES courses(course_id) ON DELETE RESTRICT)";

        try(Connection con = getConnection();
            Statement st = con.createStatement())
        {
            st.executeUpdate(students);
            st.executeUpdate(courses);
            st.executeUpdate(enrollments);

            System.out.println("Database and Tables Ready");
        }
    }
}

// STUDENT MODEL

class Student
{
    private int studentId;
    private String studentName;
    private String email;
    private String phone;
    private String department;

    Student(String studentName, String email, String phone, String department)
    {
        this.studentName = studentName;
        this.email = email;
        this.phone = phone;
        this.department = department;
    }

    Student(int studentId, String studentName, String email, String phone, String department)
    {
        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.phone = phone;
        this.department = department;
    }

    public int getStudentId()
    {
        return studentId;
    }

    public String getStudentName()
    {
        return studentName;
    }

    public String getEmail()
    {
        return email;
    }

    public String getPhone()
    {
        return phone;
    }

    public String getDepartment()
    {
        return department;
    }

    public void display()
    {
        System.out.println(studentId + " " + studentName + " " + email + " " + phone + " " + department);
    }
}

// COURSE MODEL

class Course
{
    private int courseId;
    private String courseName;
    private BigDecimal courseFee;
    private int duration;

    Course(String courseName, BigDecimal courseFee, int duration)
    {
        this.courseName = courseName;
        this.courseFee = courseFee;
        this.duration = duration;
    }

    Course(int courseId, String courseName, BigDecimal courseFee, int duration)
    {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
        this.duration = duration;
    }

    public int getCourseId()
    {
        return courseId;
    }

    public String getCourseName()
    {
        return courseName;
    }

    public BigDecimal getCourseFee()
    {
        return courseFee;
    }

    public int getDuration()
    {
        return duration;
    }

    public void display()
    {
        System.out.println(courseId + " " + courseName + " " + courseFee + " " + duration + " Months");
    }
}

// ENROLLMENT MODEL

class Enrollment
{
    private int enrollmentId;
    private int studentId;
    private int courseId;
    private BigDecimal amountPaid;
    private String status;

    Enrollment(int studentId, int courseId, BigDecimal amountPaid)
    {
        this.studentId = studentId;
        this.courseId = courseId;
        this.amountPaid = amountPaid;
    }

    public int getStudentId()
    {
        return studentId;
    }

    public int getCourseId()
    {
        return courseId;
    }

    public BigDecimal getAmountPaid()
    {
        return amountPaid;
    }

    public String getStatus()
    {
        return status;
    }
}

// DAO CLASS

class TrainingDAO
{
    // INSERT STUDENT

    public void insertStudent(Student s) throws SQLException
    {
        String query = "INSERT INTO students(student_name,email,phone,department) VALUES(?,?,?,?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setString(4, s.getDepartment());

            ps.executeUpdate();

            System.out.println("Student Inserted Successfully");
        }
    }

    // INSERT COURSE

    public void insertCourse(Course c) throws SQLException
    {
        String query = "INSERT INTO courses(course_name,course_fee,duration) VALUES(?,?,?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setString(1, c.getCourseName());
            ps.setBigDecimal(2, c.getCourseFee());
            ps.setInt(3, c.getDuration());

            ps.executeUpdate();

            System.out.println("Course Inserted Successfully");
        }
    }

    // DISPLAY ALL STUDENTS

    public ArrayList<Student> getAllStudents() throws SQLException
    {
        ArrayList<Student> list = new ArrayList<>();

        String query = "SELECT * FROM students";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query))
        {
            while(rs.next())
            {
                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("department")
                );

                list.add(s);
            }
        }

        return list;
    }

    // DISPLAY ALL COURSES

    public HashMap<Integer, Course> getAllCourses() throws SQLException
    {
        HashMap<Integer, Course> map = new HashMap<>();

        String query = "SELECT * FROM courses";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query))
        {
            while(rs.next())
            {
                Course c = new Course(
                    rs.getInt("course_id"),
                    rs.getString("course_name"),
                    rs.getBigDecimal("course_fee"),
                    rs.getInt("duration")
                );

                map.put(c.getCourseId(), c);
            }
        }

        return map;
    }

    // SEARCH STUDENT

    public Student searchStudent(int id) throws SQLException
    {
        String query = "SELECT * FROM students WHERE student_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setInt(1, id);

            try(ResultSet rs = ps.executeQuery())
            {
                if(rs.next())
                {
                    return new Student(
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("department")
                    );
                }
            }
        }

        return null;
    }

    // UPDATE STUDENT

    public boolean updateStudent(Student s) throws SQLException
    {
        String query = "UPDATE students SET student_name=?, email=?, phone=?, department=? WHERE student_id=?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setString(4, s.getDepartment());
            ps.setInt(5, s.getStudentId());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE STUDENT

    public boolean deleteStudent(int id) throws SQLException
    {
        String query = "DELETE FROM students WHERE student_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    // ENROLL STUDENT USING TRANSACTION

    public void enrollStudent(Enrollment e) throws SQLException
    {
        String studentQuery = "SELECT student_id FROM students WHERE student_id = ? FOR UPDATE";
        String courseQuery = "SELECT course_fee FROM courses WHERE course_id = ? FOR UPDATE";
        String insertQuery = "INSERT INTO enrollments(student_id,course_id,amount_paid,enrollment_status) VALUES(?,?,?,?)";

        try(Connection con = DBConnection.getConnection())
        {
            con.setAutoCommit(false);

            try
            {
                boolean studentExists = false;
                BigDecimal courseFee = null;

                try(PreparedStatement ps = con.prepareStatement(studentQuery))
                {
                    ps.setInt(1, e.getStudentId());

                    try(ResultSet rs = ps.executeQuery())
                    {
                        studentExists = rs.next();
                    }
                }

                if(!studentExists)
                    throw new SQLException("Student Not Found");

                try(PreparedStatement ps = con.prepareStatement(courseQuery))
                {
                    ps.setInt(1, e.getCourseId());

                    try(ResultSet rs = ps.executeQuery())
                    {
                        if(rs.next())
                            courseFee = rs.getBigDecimal("course_fee");
                    }
                }

                if(courseFee == null)
                    throw new SQLException("Course Not Found");

                BigDecimal paid = e.getAmountPaid();

                if(paid == null || paid.compareTo(BigDecimal.ZERO) < 0 ||
                   paid.compareTo(courseFee) > 0)
                {
                    throw new SQLException("Invalid Payment Amount");
                }

                String status = paid.compareTo(courseFee) >= 0 ? "COMPLETED" : "PENDING";

                try(PreparedStatement ps = con.prepareStatement(insertQuery))
                {
                    ps.setInt(1, e.getStudentId());
                    ps.setInt(2, e.getCourseId());
                    ps.setBigDecimal(3, paid);
                    ps.setString(4, status);

                    ps.executeUpdate();
                }

                con.commit();

                System.out.println("Student Enrolled Successfully");
                System.out.println("Enrollment Status: " + status);
            }
            catch(Exception ex)
            {
                con.rollback();
                throw ex;
            }
            finally
            {
                con.setAutoCommit(true);
            }
        }
    }

    // DISPLAY STUDENTS WITH COURSE NAMES

    public void displayEnrollments() throws SQLException
    {
        String query = "SELECT s.student_id,s.student_name,c.course_name,e.amount_paid,e.enrollment_status " +
                       "FROM enrollments e " +
                       "JOIN students s ON e.student_id=s.student_id " +
                       "JOIN courses c ON e.course_id=c.course_id";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query))
        {
            while(rs.next())
            {
                System.out.println(
                    rs.getInt("student_id") + " " +
                    rs.getString("student_name") + " " +
                    rs.getString("course_name") + " " +
                    rs.getBigDecimal("amount_paid") + " " +
                    rs.getString("enrollment_status")
                );
            }
        }
    }

    // CALCULATE PENDING FEES

    public void pendingFees() throws SQLException
    {
        String query = "SELECT s.student_name,c.course_name,c.course_fee,e.amount_paid," +
                       "(c.course_fee-e.amount_paid) AS pending " +
                       "FROM enrollments e " +
                       "JOIN students s ON e.student_id=s.student_id " +
                       "JOIN courses c ON e.course_id=c.course_id " +
                       "WHERE e.amount_paid < c.course_fee";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query))
        {
            boolean found = false;

            while(rs.next())
            {
                found = true;

                System.out.println(
                    rs.getString("student_name") + " " +
                    rs.getString("course_name") + " " +
                    "Paid: " + rs.getBigDecimal("amount_paid") + " " +
                    "Pending: " + rs.getBigDecimal("pending")
                );
            }

            if(!found)
                System.out.println("No Pending Fees");
        }
    }

    // TOTAL AMOUNT COLLECTED PER COURSE

    public void totalCollected() throws SQLException
    {
        String query = "SELECT c.course_name,COALESCE(SUM(e.amount_paid),0) AS total " +
                       "FROM courses c LEFT JOIN enrollments e " +
                       "ON c.course_id=e.course_id " +
                       "GROUP BY c.course_id,c.course_name";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query))
        {
            while(rs.next())
            {
                System.out.println(
                    rs.getString("course_name") + " " +
                    rs.getBigDecimal("total")
                );
            }
        }
    }
}

// SERVICE CLASS

class TrainingService
{
    TrainingDAO dao = new TrainingDAO();

    ArrayList<Student> students = new ArrayList<>();

    HashMap<Integer, Course> courses = new HashMap<>();

    // REFRESH STUDENTS

    public void refreshStudents() throws SQLException
    {
        students = dao.getAllStudents();
    }

    // REFRESH COURSES

    public void refreshCourses() throws SQLException
    {
        courses = dao.getAllCourses();
    }

    public void insertStudent(Student s) throws SQLException
    {
        dao.insertStudent(s);
        refreshStudents();
    }

    public void insertCourse(Course c) throws SQLException
    {
        dao.insertCourse(c);
        refreshCourses();
    }

    public void displayStudents() throws SQLException
    {
        refreshStudents();

        for(Student s : students)
        {
            s.display();
        }
    }

    public void displayCourses() throws SQLException
    {
        refreshCourses();

        for(Course c : courses.values())
        {
            c.display();
        }
    }

    public void searchStudent(int id) throws SQLException
    {
        Student s = dao.searchStudent(id);

        if(s != null)
            s.display();
        else
            System.out.println("Student Not Found");
    }

    public void updateStudent(Student s) throws SQLException
    {
        if(dao.updateStudent(s))
        {
            refreshStudents();
            System.out.println("Student Updated Successfully");
        }
        else
        {
            System.out.println("Student Not Found");
        }
    }

    public void deleteStudent(int id) throws SQLException
    {
        try
        {
            if(dao.deleteStudent(id))
            {
                refreshStudents();
                System.out.println("Student Deleted Successfully");
            }
            else
            {
                System.out.println("Student Not Found");
            }
        }
        catch(SQLIntegrityConstraintViolationException e)
        {
            System.out.println("Cannot Delete: Student Has Existing Enrollments");
        }
    }

    public void enroll(Enrollment e) throws SQLException
    {
        dao.enrollStudent(e);
    }

    public void displayEnrollments() throws SQLException
    {
        dao.displayEnrollments();
    }

    public void pendingFees() throws SQLException
    {
        dao.pendingFees();
    }

    public void totalCollected() throws SQLException
    {
        dao.totalCollected();
    }
}

// MAIN CLASS

public class Main
{
    static Scanner sc = new Scanner(System.in);

    static TrainingService service = new TrainingService();

    public static void main(String[] args)
    {
        try
        {
            DBConnection.createDatabase();
            DBConnection.createTables();

            while(true)
            {
                System.out.println("\n===== TRAINING INSTITUTE MANAGEMENT =====");
                System.out.println("1. Insert Student");
                System.out.println("2. Insert Course");
                System.out.println("3. Enroll Student");
                System.out.println("4. Display All Students");
                System.out.println("5. Display All Courses");
                System.out.println("6. Search Student");
                System.out.println("7. Update Student");
                System.out.println("8. Delete Student");
                System.out.println("9. Display Student Enrollments");
                System.out.println("10. Calculate Pending Fees");
                System.out.println("11. Total Amount Collected Per Course");
                System.out.println("12. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                try
                {
                    switch(choice)
                    {
                        case 1:
                            insertStudent();
                            break;

                        case 2:
                            insertCourse();
                            break;

                        case 3:
                            enrollStudent();
                            break;

                        case 4:
                            service.displayStudents();
                            break;

                        case 5:
                            service.displayCourses();
                            break;

                        case 6:
                            System.out.print("Enter Student ID: ");
                            service.searchStudent(sc.nextInt());
                            break;

                        case 7:
                            updateStudent();
                            break;

                        case 8:
                            System.out.print("Enter Student ID: ");
                            service.deleteStudent(sc.nextInt());
                            break;

                        case 9:
                            service.displayEnrollments();
                            break;

                        case 10:
                            service.pendingFees();
                            break;

                        case 11:
                            service.totalCollected();
                            break;

                        case 12:
                            System.out.println("Application Closed");
                            sc.close();
                            return;

                        default:
                            System.out.println("Invalid Choice");
                    }
                }
                catch(Exception e)
                {
                    System.out.println("Operation Failed: " + e.getMessage());
                }
            }
        }
        catch(Exception e)
        {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    static void insertStudent() throws SQLException
    {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        Student s = new Student(name, email, phone, department);

        service.insertStudent(s);
    }

    static void insertCourse() throws SQLException
    {
        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course Fee: ");
        BigDecimal fee = sc.nextBigDecimal();

        System.out.print("Enter Duration in Months: ");
        int duration = sc.nextInt();
        sc.nextLine();

        Course c = new Course(name, fee, duration);

        service.insertCourse(c);
    }

    static void enrollStudent() throws SQLException
    {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();

        System.out.print("Enter Amount Paid: ");
        BigDecimal paid = sc.nextBigDecimal();
        sc.nextLine();

        Enrollment e = new Enrollment(studentId, courseId, paid);

        service.enroll(e);
    }

    static void updateStudent() throws SQLException
    {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter New Department: ");
        String department = sc.nextLine();

        Student s = new Student(id, name, email, phone, department);

        service.updateStudent(s);
    }
}