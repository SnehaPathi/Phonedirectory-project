package myproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class search_data {

    // Method to search a contact from the PhoneDirectory table based on name
    public Contact searchContact(String name) {
        Contact contact = null;  // Initialize contact object
        try {
            Connection connection = OracleDBConnection.getConnection();
            if (connection != null) {
                System.out.println("Database connection established.");
                String name1=name.toLowerCase();

                String searchSQL = "SELECT * FROM PhoneDirectory WHERE name = ?"; // Use UPPER for case-insensitivity
                try (PreparedStatement preparedStatement = connection.prepareStatement(searchSQL)) {
                    preparedStatement.setString(1, name1);
                    ResultSet resultSet = preparedStatement.executeQuery();
                    
                    if (resultSet.next()) {
                        // Fetching data from the result set
                        String contactName = resultSet.getString("name");
                        String phone = resultSet.getString("phone_number");
                        String email = resultSet.getString("email");

                        // Logging the fetched data
                        System.out.println("Data retrieved from database:");
                        System.out.println("Name: " + contactName);
                        System.out.println("Phone: " + phone);
                        System.out.println("Email: " + email);

                        // Create a Contact object with the fetched details
                        contact = new Contact(contactName, phone, email);
                    } else {
                        System.out.println("No contact found with the provided name.");
                    }
                } catch (SQLException e) {
                    System.err.println("SQL error: " + e.getMessage());
                    e.printStackTrace();
                } finally {
                    try {
                        connection.close();
                        System.out.println("Database connection closed successfully.");
                    } catch (SQLException e) {
                        System.err.println("Error while closing the connection: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
            } else {
                System.out.println("Failed to establish a database connection.");
            }
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
        return contact;  // Return the contact object
    }
}
