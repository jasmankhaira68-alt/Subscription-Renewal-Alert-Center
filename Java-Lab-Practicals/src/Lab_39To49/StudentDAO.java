package Lab_39To49;

import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    // Create Student table
    public void createTable() throws SQLException {

        String sql = "CREATE TABLE IF NOT EXISTS Students (" +
                     "id INT PRIMARY KEY, " +
                     "name VARCHAR(50), " +
                     "age INT, " +
                     "course VARCHAR(50))";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate(sql);
            System.out.println("Table created successfully");
        }
    }

    // INSERT operation
    public void insertStudent(Student s) throws SQLException {

        String sql = "INSERT INTO Students VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            con.setAutoCommit(false);

            try {
                ps.setInt(1, s.id);
                ps.setString(2, s.name);
                ps.setInt(3, s.age);
                ps.setString(4, s.course);

                ps.executeUpdate();

                con.commit();
                System.out.println("Student inserted successfully");

            } catch (SQLException e) {

                con.rollback();
                System.out.println("Transaction rolled back");
                throw e;

            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    // SELECT operation using ArrayList
    public ArrayList<Student> getStudents() throws SQLException {

        ArrayList<Student> list = new ArrayList<>();

        String sql = "SELECT * FROM Students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Student s = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("course")
                );

                list.add(s);
            }
        }

        return list;
    }

    // UPDATE operation
    public void updateStudent(int id, String name)
            throws SQLException {

        String sql = "UPDATE Students SET name = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            con.setAutoCommit(false);

            try {
                ps.setString(1, name);
                ps.setInt(2, id);

                int rows = ps.executeUpdate();

                con.commit();

                if (rows > 0) {
                    System.out.println("Student updated successfully");
                } else {
                    System.out.println("Student not found");
                }

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Transaction rolled back");
                throw e;

            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    // DELETE operation
    public void deleteStudent(int id) throws SQLException {

        String sql = "DELETE FROM Students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            con.setAutoCommit(false);

            try {
                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                con.commit();

                if (rows > 0) {
                    System.out.println("Student deleted successfully");
                } else {
                    System.out.println("Student not found");
                }

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Transaction rolled back");
                throw e;

            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    // ResultSetMetaData and DatabaseMetaData
    public void showMetadata() throws SQLException {

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Students")) {

            ResultSetMetaData rsmd = rs.getMetaData();

            System.out.println("\nColumn Information:");

            for (int i = 1; i <= rsmd.getColumnCount(); i++) {

                System.out.println(
                    rsmd.getColumnName(i) + " - " +
                    rsmd.getColumnTypeName(i)
                );
            }

            DatabaseMetaData dbmd = con.getMetaData();

            System.out.println("\nDatabase Information:");
            System.out.println("Database: " + dbmd.getDatabaseProductName());
            System.out.println("Version: " + dbmd.getDatabaseProductVersion());
        }
    }
}
