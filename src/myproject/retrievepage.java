package myproject;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import javax.swing.*;

public class retrievepage extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    JTextArea textArea;
    JButton previous;

    public retrievepage() {
        new retrievepagedb().updatecontactfile();  

        setTitle("Contact Information Viewer");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(textArea);

        previous = new JButton("Back");
        previous.addActionListener(this);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(previous);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        displayFileContents("PhoneDirectory.txt");
        
        setVisible(true);
    }

    private void displayFileContents(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                textArea.append(line + "\n");
            }
        } catch (IOException e) {
            textArea.setText("Error: Unable to load file.");
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == previous) {
            setVisible(false);
            new second_page();
        }
    }

    public static void main(String[] args) {
        new retrievepage();
    }
}