package myproject;
import javax.swing.*;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Remove_page {

    public Remove_page() {
       
        JFrame frame = new JFrame("Remove Contact");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(null);

       
        JLabel nameLabel = new JLabel("Contact Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 17));
        nameLabel.setBounds(50, 50, 120, 30);
        JTextField nameField = new JTextField();
        nameField.setBounds(180, 50, 170, 30);

        
        JButton removeButton = new JButton("Remove");
        removeButton.setBounds(100, 120, 95, 30);
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBounds(220, 120, 95, 30);

       
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(removeButton);
        frame.add(cancelButton);

    
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();

                
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a Name to remove!", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                	Remove_data r =new Remove_data();
                	r.deleteContact(name);
                    JOptionPane.showMessageDialog(frame, "Contact removed successfully!");
                    frame.dispose(); 
                    new second_page(); 
                }
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); 
                new second_page(); 
            }
        });

        frame.setVisible(true);
    }

   
    public static void main(String[] args) {
        new Remove_page(); // Create an instance of Remove_page
    }
}
