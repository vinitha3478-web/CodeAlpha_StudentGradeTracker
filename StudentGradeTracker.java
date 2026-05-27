import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class StudentGradeTrackerGUI extends JFrame implements ActionListener {

    JLabel titleLabel, nameLabel, markLabel;
    JTextField nameField, markField;
    JButton addButton, showButton;

    String report = "";
    int total = 0, count = 0;
    int highest = Integer.MIN_VALUE;
    int lowest = Integer.MAX_VALUE;


    Color BG_COLOR = new Color(242, 243, 247);        
    Color CARD_BG = new Color(255, 255, 255);         
    Color TEXT_DARK = new Color(44, 53, 64);          
    
    
    Color PASTEL_GREEN = new Color(207, 237, 217);    
    Color PASTEL_ORANGE = new Color(255, 223, 196);   

    public StudentGradeTrackerGUI() {

        setTitle("Student Grade Tracker");
        setSize(460, 440);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        // Main background panel
        JPanel containerPanel = new JPanel();
        containerPanel.setBackground(BG_COLOR);
        containerPanel.setLayout(new BorderLayout());
        containerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Inside aesthetic card panel
        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(CARD_BG);
        cardPanel.setLayout(new GridBagLayout());
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 233, 240), 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title 
        titleLabel = new JLabel("Student Grade Tracker", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(TEXT_DARK);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        cardPanel.add(titleLabel, gbc);

        //  Name Input
        nameLabel = new JLabel("Student Name");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        nameLabel.setForeground(TEXT_DARK);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        cardPanel.add(nameLabel, gbc);

        nameField = new JTextField(20);
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        nameField.setBackground(BG_COLOR);
        nameField.setForeground(TEXT_DARK);
        nameField.setCaretColor(TEXT_DARK);
        nameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(218, 222, 232), 1, true),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        cardPanel.add(nameField, gbc);

        //  Mark Input
        markLabel = new JLabel("Student Mark");
        markLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        markLabel.setForeground(TEXT_DARK);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        cardPanel.add(markLabel, gbc);

        markField = new JTextField(20);
        markField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        markField.setBackground(BG_COLOR);
        markField.setForeground(TEXT_DARK);
        markField.setCaretColor(TEXT_DARK);
        markField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(218, 222, 232), 1, true),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        cardPanel.add(markField, gbc);

        
        addButton = new JButton("Add Student");
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        addButton.setBackground(PASTEL_GREEN);
        addButton.setForeground(TEXT_DARK); 
        addButton.setOpaque(true);
        addButton.setBorderPainted(false);
        addButton.setFocusPainted(false);
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 1; gbc.weightx = 0.5;
        cardPanel.add(addButton, gbc);

        showButton = new JButton("Show Report");
        showButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        showButton.setBackground(PASTEL_ORANGE);
        showButton.setForeground(TEXT_DARK); 
        showButton.setOpaque(true);
        showButton.setBorderPainted(false);
        showButton.setFocusPainted(false);
        showButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        showButton.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        gbc.gridx = 1; gbc.gridy = 5; gbc.gridwidth = 1; gbc.weightx = 0.5;
        cardPanel.add(showButton, gbc);

        // Action Listeners
        addButton.addActionListener(this);
        showButton.addActionListener(this);

        containerPanel.add(cardPanel, BorderLayout.CENTER);
        add(containerPanel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {
            try {
                String name = nameField.getText().trim();
                String markStr = markField.getText().trim();

                if (name.isEmpty() || markStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Message", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int mark = Integer.parseInt(markStr);

                report += String.format(" %-20s : %d\n", name, mark);
                total += mark;
                count++;

                if (mark > highest) highest = mark;
                if (mark < lowest)  lowest = mark;

                JOptionPane.showMessageDialog(this, "Student Added Successfully!");

                nameField.setText("");
                markField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (e.getSource() == showButton) {
            if (count == 0) {
                JOptionPane.showMessageDialog(this, "No student data available yet.", "Report", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double average = (double) total / count;

            JTextArea area = new JTextArea(
                    "====================================\n" +
                    "          STUDENT REPORT            \n" +
                    "====================================\n\n" +
                    report +
                    "\n------------------------------------\n" +
                    String.format(" Average Mark : %.2f\n", average) +
                    " Highest Mark : " + highest + "\n" +
                    " Lowest Mark  : " + lowest + "\n" +
                    "===================================="
            );

            area.setFont(new Font("Consolas", Font.PLAIN, 14));
            area.setBackground(CARD_BG);
            area.setForeground(TEXT_DARK);
            area.setEditable(false);
            area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 233, 240), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
            ));

            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Final Report", JOptionPane.PLAIN_MESSAGE);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}
        
        new StudentGradeTrackerGUI();
    }
}
