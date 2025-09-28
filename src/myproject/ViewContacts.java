package myproject;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ViewContacts {

    public static void viewPhoneDirectoryContacts() {
        Connection connection = null;
        try {
            // Establish connection
            connection = OracleDBConnection.getConnection();
            
            if (connection != null) {
                System.out.println("Connection established, fetching contacts from PhoneDirectory...");
                
                // SQL query to fetch all records from PhoneDirectory
                String selectSQL = "SELECT * FROM PhoneDirectory";
                
                // Create statement and execute query
                try (Statement statement = connection.createStatement(); ResultSet rs = statement.executeQuery(selectSQL)) {
                    
                    // Check if any records exist
                    if (!rs.isBeforeFirst()) {
                        System.out.println("No contacts found in PhoneDirectory.");
                    } else {
                        // Print the retrieved contacts
                    	System.out.println("Contacts in PhoneDirectory:");
                        System.out.printf("%-20s %-15s %-30s%n", "Name", "Phone Number", "Email");
                        System.out.println("------------------------------------------------------------");

                        while (rs.next()) {
                            String name = rs.getString("name");
                            String phone = rs.getString("phone_number");
                            String email = rs.getString("email");

                            System.out.printf("%-20s %-15s %-30s%n", name, phone, (email != null ? email : "No email"));
                            // Debugging log to ensure the loop is working

                        }
                    }
                } catch (SQLException e) {
                    System.err.println("Error fetching data: " + e.getMessage());
                } 
            } else {
                System.out.println("Failed to obtain a database connection.");
            }
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        } finally {
            // Close the connection in the finally block
            if (connection != null) {
                try {
                    connection.close();
                    System.out.println("Database connection closed successfully.");
                } catch (SQLException e) {
                    System.err.println("Error while closing the connection: " + e.getMessage());
                }
            }
        }
    }

    public static void main(String[] args) {
        viewPhoneDirectoryContacts();  // Call method to view contacts
    }
}
