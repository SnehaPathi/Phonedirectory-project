package myproject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class second_page implements ActionListener {
    JButton backButton;  // Declare as instance variable
    JFrame frame;  // Declare as instance variable
    
    public second_page() {
        
        frame = new JFrame("Second Page");  // Use the instance variable here
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); 
        
        JLabel label = new JLabel("Phone Directory");
        label.setFont(new Font("Times New Roman", Font.BOLD, 40)); 
        label.setHorizontalAlignment(SwingConstants.CENTER); 
        label.setBounds(0, 20, 800, 50); 
        frame.add(label);
        
        JButton addContactButton = new JButton("Add Contact");
        addContactButton.setBounds(300, 100, 200, 50); 
        addContactButton.setBackground(new Color(40, 167, 69));
        addContactButton.setForeground(Color.WHITE);
        addContactButton.setFont(new Font("Arial", Font.PLAIN, 16));
        frame.add(addContactButton);
        
        JButton removeContactButton = new JButton("Remove Contact");
        removeContactButton.setBounds(300, 160, 200, 50); 
        removeContactButton.setBackground(new Color(220, 53, 69));
        removeContactButton.setForeground(Color.WHITE);
        removeContactButton.setFont(new Font("Arial", Font.PLAIN, 16));
        frame.add(removeContactButton);
        
        JButton searchContactButton = new JButton("Search Contact");
        searchContactButton.setBounds(300, 220, 200, 50); 
        searchContactButton.setBackground(new Color(0, 123, 255));
        searchContactButton.setForeground(Color.WHITE);
        searchContactButton.setFont(new Font("Arial", Font.PLAIN, 16));
        frame.add(searchContactButton);
        
        JButton retrieveContactButton = new JButton("Retrieve Contact");
        retrieveContactButton.setBounds(300, 280, 200, 50); 
        retrieveContactButton.setBackground(new Color(111, 66, 193)); 
        retrieveContactButton.setForeground(Color.WHITE);
        retrieveContactButton.setFont(new Font("Arial", Font.PLAIN, 16));
        frame.add(retrieveContactButton);
        
        backButton = new JButton("Back to Home");  // Assign to the instance variable
        backButton.setBounds(300, 340, 200, 50); 
        backButton.setBackground(new Color(23, 162, 184)); 
        backButton.setFont(new Font("Arial", Font.PLAIN, 16));
        frame.add(backButton);
        
        backButton.addActionListener(this);  // Listen for the back button action
        
        addContactButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); 
                new Add_page(); 
            }
        });
        
        removeContactButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); 
                new Remove_page(); 
            }
        });
        
        searchContactButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); 
                new search_page(); 
            }
        });
        
        retrieveContactButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new retrievepage();
            }
        });

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            frame.dispose();  // Dispose of the current frame
            firstswing f = new firstswing();  // Create a new instance of the first page class
        }
    }
}
