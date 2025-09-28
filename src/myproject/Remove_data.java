package myproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Remove_data {
    // Method to delete a contact from the PhoneDirectory table based on name
	public void deleteContact(String name) {
	    try {
	        Connection connection = OracleDBConnection.getConnection();
	        if (connection != null) {
	            connection.setAutoCommit(false); // Disable auto-commit if necessary
	            String deleteSQL = "DELETE FROM PhoneDirectory WHERE name = ?";
	            
	            try (PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {
	                preparedStatement.setString(1, name);
	                int rowsDeleted = preparedStatement.executeUpdate();
	                if (rowsDeleted > 0) {
	                    System.out.println("Contact deleted successfully!");
	                } else {
	                    System.out.println("No contact found with the provided name.");
	                }
	                connection.commit(); // Explicitly commit the transaction
	            } catch (SQLException e) {
	                System.err.println("Failed to delete contact: " + e.getMessage());
	                e.printStackTrace();
	                connection.rollback(); // Rollback in case of failure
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
	            System.out.println("Failed to obtain a database connection.");
	        }
	    } catch (Exception e) {
	        System.err.println("An error occurred: " + e.getMessage());
	        e.printStackTrace();
	    }
	}


}
