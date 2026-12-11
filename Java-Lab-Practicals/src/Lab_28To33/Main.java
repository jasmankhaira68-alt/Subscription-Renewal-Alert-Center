package Lab_28To33;


import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class Main {

    public static void main(String[] args) {

        try {

            // Establish connection
            Connection con = DBConnection.getConnection();

            System.out.println("Database connected successfully");

            // Create Statement
            Statement st = con.createStatement();

            // Create Student table
            String create = "CREATE TABLE IF NOT EXISTS Student (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "age INT, " +
                    "course VARCHAR(50))";

            st.executeUpdate(create);

            System.out.println("Student table created");

            // Clear previous records for repeatable output
            st.executeUpdate("DELETE FROM Student");

            // Insert records
            st.executeUpdate(
                "INSERT INTO Student VALUES (1, 'Rahul', 20, 'Java')"
            );

            st.executeUpdate(
                "INSERT INTO Student VALUES (2, 'Aman', 21, 'Python')"
            );

            st.executeUpdate(
                "INSERT INTO Student VALUES (3, 'Priya', 19, 'DBMS')"
            );

            System.out.println("Records inserted successfully");

            // Retrieve records
            ResultSet rs = st.executeQuery("SELECT * FROM Student");

            System.out.println("\nStudent Records:");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("age") + " " +
                    rs.getString("course")
                );
            }

            rs.close();
            st.close();
            con.close();

            System.out.println("\nDatabase connection closed");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
