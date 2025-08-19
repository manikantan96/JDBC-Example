import java.sql.*;

public class JDBCExample {

    // Change these as per your DB setup
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/testdb"; 
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASSWORD = "password";

    public static void main(String[] args) {
        Connection conn = null;
        try {
            // 1. Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connect to database
            conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
            System.out.println("✅ Connected to database!");

            // 3. Create users table (if not exists)
            String createTableSQL = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "email VARCHAR(100))";
            Statement stmt = conn.createStatement();
            stmt.execute(createTableSQL);

            // 4. Insert user data (PreparedStatement prevents SQL injection)
            String insertSQL = "INSERT INTO users (name, email) VALUES (?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertSQL);
            insertStmt.setString(1, "Alice");
            insertStmt.setString(2, "alice@example.com");
            insertStmt.executeUpdate();

            insertStmt.setString(1, "Bob");
            insertStmt.setString(2, "bob@example.com");
            insertStmt.executeUpdate();
            System.out.println("✅ Inserted sample users!");

            // 5. Fetch and display data
            String selectSQL = "SELECT * FROM users";
            ResultSet rs = stmt.executeQuery(selectSQL);
            System.out.println("\n📌 Users in DB:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                                   rs.getString("name") + " | " +
                                   rs.getString("email"));
            }

            // 6. Update a record
            String updateSQL = "UPDATE users SET email=? WHERE name=?";
            PreparedStatement updateStmt = conn.prepareStatement(updateSQL);
            updateStmt.setString(1, "alice@newdomain.com");
            updateStmt.setString(2, "Alice");
            int rowsUpdated = updateStmt.executeUpdate();
            System.out.println("\n🔄 Rows updated: " + rowsUpdated);

            // 7. Delete a record
            String deleteSQL = "DELETE FROM users WHERE name=?";
            PreparedStatement deleteStmt = conn.prepareStatement(deleteSQL);
            deleteStmt.setString(1, "Bob");
            int rowsDeleted = deleteStmt.executeUpdate();
            System.out.println("❌ Rows deleted: " + rowsDeleted);

        } catch (ClassNotFoundException e) {
            System.out.println("⚠ JDBC Driver not found! Add MySQL Connector JAR.");
        } catch (SQLException e) {
            System.out.println("⚠ Database error: " + e.getMessage());
        } finally {
            try {
                if (conn != null) conn.close();
                System.out.println("\n🔒 Connection closed.");
            } catch (SQLException e) {
                System.out.println("⚠ Error closing connection: " + e.getMessage());
            }
        }
    }
}