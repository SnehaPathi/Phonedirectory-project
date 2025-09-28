package myproject;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.geom.RoundRectangle2D;

public class firstswing {
    public static void main(String[] args) {
    	  launch();
    }
    	  public static void launch() {
        JFrame frame = new JFrame("Phone Directory");
        frame.setSize(1000, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); 


       
        int frameWidth = frame.getWidth();
        int frameHeight = frame.getHeight();

     
        JLabel heading = new JLabel("Phone Directory");
        heading.setFont(new Font("Times New Roman", Font.BOLD, 40));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBounds((frameWidth - 600) / 2, 50, 600, 50); 
        frame.add(heading);

       
        JLabel label = new JLabel("Enter your name:");
        label.setFont(new Font("Arial", Font.BOLD, 19));
        label.setBounds((frameWidth - 600) / 2, 150, 200, 30);
        frame.add(label);

        
        JTextField textField = new JTextField();
        textField.setFont(new Font("Arial", Font.PLAIN, 20));
        textField.setBounds((frameWidth - 600) / 2 + 250, 150, 250, 40); // Aligned with the label
        addFocusBorder(textField);
        frame.add(textField);

       
        JLabel label2 = new JLabel("Enter your phone number:");
        label2.setFont(new Font("Arial", Font.BOLD, 19));
        label2.setBounds((frameWidth - 600) / 2, 220, 250, 30); // Centered position
        frame.add(label2);

       
        JTextField textField2 = new JTextField();
        textField2.setFont(new Font("Arial", Font.PLAIN, 20));
        textField2.setBounds((frameWidth - 600) / 2 + 250, 220, 250, 40); 
        addFocusBorder(textField2);
        frame.add(textField2);

       
        JButton bt1 = new RoundedButton("Next");
        bt1.setBackground(new Color(142, 198, 63));
        bt1.setForeground(Color.WHITE);
        bt1.setFont(new Font("Arial", Font.PLAIN, 25));
        bt1.setBounds((frameWidth - 200) / 2, 300, 200, 50); 
        frame.add(bt1);

      
        JLabel validationLabel = new JLabel();
        validationLabel.setFont(new Font("Arial", Font.BOLD, 14));
        validationLabel.setForeground(Color.RED);
        validationLabel.setBounds((frameWidth - 500) / 2, 380, 500, 30); 
        frame.add(validationLabel);

        
        frame.setVisible(true);

     
        bt1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nameInput = textField.getText().trim();
                String phoneInput = textField2.getText().trim();

                if (nameInput.isEmpty() || phoneInput.isEmpty()) {
                    validationLabel.setText("Please enter both your name and phone number.");
                } else if ("Raj".equalsIgnoreCase(nameInput) && "6303140899".equals(phoneInput)) {
                    frame.dispose();
                    new second_page();
                } else {
                    validationLabel.setText("Invalid name or phone number. Please try again.");
                }
            }
        });
    }

 
    private static void addFocusBorder(JTextField textField) {
        Border defaultBorder = textField.getBorder();
        Border focusBorder = BorderFactory.createLineBorder(new Color(0, 0, 129), 2); 
        textField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                textField.setBorder(focusBorder);
            }

            @Override
            public void focusLost(FocusEvent e) {
                textField.setBorder(defaultBorder);
            }
        });
    }

 
    static class RoundedButton extends JButton {
        private static final int RADIUS = 20;

        public RoundedButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), RADIUS, RADIUS);
            super.paintComponent(g);
            g2.dispose();
        }

        @Override
        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getForeground());
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, RADIUS, RADIUS);
            g2.dispose();
        }

        @Override
        public boolean contains(int x, int y) {
            return new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), RADIUS, RADIUS).contains(x, y);
        }
    }
}
