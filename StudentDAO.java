import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public void addStudent(Student s) throws SQLException {
        Connection con = DatabaseConnection.getConnection();
        String query = "INSERT INTO students(name, roll_no, department, email, phone, marks) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, s.getName());
        ps.setString(2, s.getRollNo());
        ps.setString(3, s.getDepartment());
        ps.setString(4, s.getEmail());
        ps.setString(5, s.getPhone());
        ps.setInt(6, s.getMarks());
        ps.executeUpdate();
        con.close();
    }

    public List<Student> getAllStudents() throws SQLException {
        Connection con = DatabaseConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        List<Student> list = new ArrayList<>();
        while (rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setRollNo(rs.getString("roll_no"));
            s.setDepartment(rs.getString("department"));
            s.setEmail(rs.getString("email"));
            s.setPhone(rs.getString("phone"));
            s.setMarks(rs.getInt("marks"));
            list.add(s);
        }
        con.close();
        return list;
    }
}
