import java.sql.*;

public class StudentDAO {

    // CREATE
    public static void addStudent(int id, String name, int grade) {
        String sql = "INSERT INTO students VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, grade);
            ps.executeUpdate();

            System.out.println("Student added");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ
    public static void getAllStudents() {
        String sql = "SELECT * FROM students";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getInt("grade")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public static void updateGrade(int id, int newGrade) {
        String sql = "UPDATE students SET grade=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, newGrade);
            ps.setInt(2, id);
            ps.executeUpdate();

            System.out.println("Student updated");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Student deleted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
