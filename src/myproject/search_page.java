package myproject;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class search_page extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTextField searchField;
    private JButton searchButton;
    private JPanel resultPanel;
    private JLabel nameLabel, phoneLabel, emailLabel;

    public search_page() {
        setTitle("Search Contact");
        setLayout(null);
        setSize(600, 400);

        // Search label and field
        JLabel searchLabel = new JLabel("Enter Name:");
        searchLabel.setBounds(50, 50, 150, 30);
        searchLabel.setFont(new Font("Arial", Font.BOLD, 17));
        add(searchLabel);

        searchField = new JTextField();
        searchField.setBounds(200, 50, 250, 30);
        add(searchField);

        // Search button
        searchButton = new JButton("Search");
        searchButton.setBounds(250, 100, 100, 40);
        
        add(searchButton);

        // Panel for showing results
        resultPanel = new JPanel();
        resultPanel.setBounds(50, 180, 500, 150);
        resultPanel.setLayout(new GridLayout(3, 1));
        resultPanel.setBorder(BorderFactory.createTitledBorder("Contact Details"));
        resultPanel.setFont(new Font("SansSerif", Font.BOLD, 12));

        nameLabel = new JLabel("Name: ");
        phoneLabel = new JLabel("Phone: ");
        emailLabel = new JLabel("Email: ");

        Font labelFont = new Font("SansSerif", Font.BOLD, 15);
        nameLabel.setFont(labelFont);
        phoneLabel.setFont(labelFont);
        emailLabel.setFont(labelFont);

        
        resultPanel.add(nameLabel);
        resultPanel.add(phoneLabel);
        resultPanel.add(emailLabel);

        add(resultPanel);

        // Search button logic
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = searchField.getText().trim();
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter a name.");
                } else {
                    System.out.println("Searching for contact: " + name);
                    search_data s = new search_data();
                    Contact contact = s.searchContact(name);  // Get contact details
                    if (contact != null) {
                        System.out.println("Contact found, updating labels.");
                        nameLabel.setText("Name: " + contact.getName());
                        phoneLabel.setText("Phone: " + contact.getPhone());
                        emailLabel.setText("Email: " + contact.getEmail());
                    } else {
                        System.out.println("No contact found, clearing labels.");
                        JOptionPane.showMessageDialog(null, "Contact not found.");
                        nameLabel.setText("Name: ");
                        phoneLabel.setText("Phone: ");
                        emailLabel.setText("Email: ");
                    }
                }
            }
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public static void main(String[] args) {
        new search_page();
    }
}
