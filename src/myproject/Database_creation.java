package myproject;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Database_creation {
    public static void createPhoneDirectoryTable() {
    	try {
        Connection connection = OracleDBConnection.getConnection();
        
        if (connection != null) {
            System.out.println("Connection established, proceeding to create the table...");
            String createTableSQL = "CREATE TABLE PhoneDirectory (name VARCHAR2(100 CHAR) NOT NULL,phone_number VARCHAR2(15 CHAR) UNIQUE NOT NULL,email VARCHAR2(100 CHAR))";
            try (Statement statement = connection.createStatement())
            {
                statement.execute(createTableSQL);
                System.out.println("Table 'PhoneDirectory' created successfully!");
            } 
            catch (SQLException e) {
                System.err.println("Failed to create table: " + e.getMessage());
                e.printStackTrace();
            } 
            finally {
                try {
                    connection.close();
                    System.out.println("Database connection closed successfully.");
                } catch (SQLException e) {
                    System.err.println("Error while closing the connection: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        } else {
            System.out.println("Failed to obtain a database connection.");
        }
    	}catch(Exception ec) {}
    }
    public static void main(String[] args) {
        createPhoneDirectoryTable();
    }
}
