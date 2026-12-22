import java.awt.*;
import javax.swing.*;

public class StudentGUI {

    public static void main(String[] args) {

        // Main window
        JFrame frame = new JFrame("ACADEX");

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(23, 36, 59));

        JLabel title = new JLabel("ACADEX");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.WHITE);

        header.add(title);

        // Main panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 2, 15, 15));
        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // Labels
        JLabel id = new JLabel("Student ID");
        JLabel name = new JLabel("Student Name");
        JLabel age = new JLabel("Age");
        JLabel course = new JLabel("Course");
        JLabel studentType = new JLabel("Student Type");

        // Text fields
        JTextField txtID = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtAge = new JTextField();
        JTextField txtCourse = new JTextField();

        // Dropdown
        String[] types = {"Degree", "Diploma"};
        JComboBox<String> type = new JComboBox<>(types);

        // Buttons
        JButton add = new JButton("Add Student");
        JButton clear = new JButton("Clear");
        JButton exit = new JButton("Exit");

        // Button design
        add.setBackground(new Color(37, 99, 235));
        add.setForeground(Color.WHITE);
        add.setFocusPainted(false);

        clear.setBackground(Color.WHITE);
        exit.setBackground(Color.WHITE);

        // Add components
        panel.add(id);
        panel.add(txtID);

        panel.add(name);
        panel.add(txtName);

        panel.add(age);
        panel.add(txtAge);

        panel.add(course);
        panel.add(txtCourse);

        panel.add(studentType);
        panel.add(type);

        panel.add(add);
        panel.add(clear);
        panel.add(exit);

        // Window settings
        frame.add(header, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);

        frame.setSize(550, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}