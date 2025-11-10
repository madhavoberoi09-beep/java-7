import java.sql.*;

public class ReadEmployeeData {
    public static void main(String[] args) {
        // Database credentials
        String url = "jdbc:mysql://localhost:3306/your_database_name"; // Replace with your DB name
        String user = "root";     // Replace with your MySQL username
        String password = "your_password"; // Replace with your MySQL password

        try {
            // 1️⃣ Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Database connected successfully!");

            // 3️⃣ Create a Statement object
            Statement stmt = conn.createStatement();

            // 4️⃣ Execute a SQL SELECT query
            String query = "SELECT * FROM Employee";
            ResultSet rs = stmt.executeQuery(query);

            // 5️⃣ Process the ResultSet and display data
            System.out.println("\n--- Employee Records ---");
            while (rs.next()) {
                int id = rs.getInt("EmpID");
                String name = rs.getString("Name");
                double salary = rs.getDouble("Salary");

                System.out.println("EmpID: " + id + ", Name: " + name + ", Salary: " + salary);
            }
            System.out.println("------------------------");

            // 6️⃣ Close resources
            rs.close();
            stmt.close();
            conn.close();
            System.out.println("✅ Connection closed.");

        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found.");
        } catch (SQLException e) {
            System.out.println("❌ Database error: " + e.getMessage());
        }
    }
}
