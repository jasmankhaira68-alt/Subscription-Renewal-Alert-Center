package Lab_34To38;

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

            // Create Employee table
            String create = "CREATE TABLE IF NOT EXISTS Employee (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "salary DOUBLE)";

            st.executeUpdate(create);

            System.out.println("Employee table created");

            // Insert records
            st.executeUpdate(
                "INSERT IGNORE INTO Employee VALUES (1, 'Rahul', 30000)"
            );

            st.executeUpdate(
                "INSERT IGNORE INTO Employee VALUES (2, 'Aman', 35000)"
            );

            st.executeUpdate(
                "INSERT IGNORE INTO Employee VALUES (3, 'Priya', 40000)"
            );

            System.out.println("Data inserted successfully");

            // Retrieve records
            ResultSet rs = st.executeQuery("SELECT * FROM Employee");

            System.out.println("\nEmployee Details:");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getDouble("salary")
                );
            }

            // Close resources
            rs.close();
            st.close();
            con.close();

            System.out.println("\nConnection closed");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
