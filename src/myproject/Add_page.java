package myproject;

import javax.swing.*;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Add_page {
    public Add_page() {
        // Create a new frame for the Add Contact page
        JFrame frame = new JFrame("Add Contact");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Use DISPOSE_ON_CLOSE instead of EXIT_ON_CLOSE
        frame.setLayout(null);

        // Create a heading label and set its bounds
        JLabel headingLabel = new JLabel("Add Contact");
        headingLabel.setFont(new Font("Times New Roman", Font.BOLD, 24)); // Adjusted font size for heading
        headingLabel.setBounds(100, 10, 200, 30); // Centered position
        frame.add(headingLabel);

        // Create labels and text fields with increased sizes
        JLabel nameLabel = new JLabel("Contact Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 17));
        nameLabel.setBounds(50, 60, 150, 30); // Positioned above the text field
        JTextField nameField = new JTextField();
        nameField.setBounds(200, 60, 180, 30); // Adjusted to align with the label

        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setFont(new Font("Arial", Font.BOLD, 17));
        phoneLabel.setBounds(50, 100, 150, 30); // Positioned above the text field
        JTextField phoneField = new JTextField();
        phoneField.setBounds(200, 100, 180, 30); // Adjusted to align with the label
        
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 17));
        emailLabel.setBounds(50, 140, 150, 30); // Positioned above the text field
        JTextField emailField = new JTextField();
        emailField.setBounds(200, 140, 180, 30); // Adjusted to align with the label

        // Create buttons
        JButton saveButton = new JButton("Save");
        saveButton.setBounds(100, 210, 80, 30); // Positioned in the center
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBounds(200, 210, 80, 30); // Positioned in the center

        // Add components to the frame
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(phoneLabel);
        frame.add(phoneField);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(saveButton);
        frame.add(cancelButton);

        // Add action listeners
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String phone = phoneField.getText().trim();
                String email = emailField.getText().trim();

                // Validate input
                if (name.isEmpty() || phone.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Name and Phone number cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    // Insert contact into the database
                    Inserting_data i = new Inserting_data();
                    i.insertContact(name, phone, email);

                    // Show success message and close the frame
                    JOptionPane.showMessageDialog(frame, "Contact saved successfully!");
                    frame.dispose(); // Close the add contact frame
                }
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); // Close the add contact frame
                new second_page();
            }
        });

        frame.setVisible(true);
    }

    // Main method to run the Add_page class
    public static void main(String[] args) {
        new Add_page(); // Create an instance of Add_page
    }
}
