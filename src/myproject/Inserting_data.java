package myproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Inserting_data {
    public  void insertContact(String name, String phoneNumber, String email) {
        try {
        	  Connection connection = OracleDBConnection.getConnection(); 
            if (connection != null) {
                String insertSQL = "INSERT INTO PhoneDirectory (name, phone_number, email) VALUES (?, ?, ?)";
                try (PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {
                    preparedStatement.setString(1, name);
                    preparedStatement.setString(2, phoneNumber);
                    preparedStatement.setString(3, email);
                    int rowsInserted = preparedStatement.executeUpdate();
                    if (rowsInserted > 0) {
                        System.out.println("A new contact was inserted successfully!");
                    }
                } catch (SQLException e) {
                    System.err.println("Failed to insert contact: " + e.getMessage());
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
                System.out.println("Failed to obtain a database connection.");
            }
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
