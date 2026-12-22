import java.awt.BorderLayout;
import javax.swing.*;

public class PolyDemo {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Polymorphic references: base-class type, derived-class objects
            Student degree = new DegreeStudent("Ali", "D001", 20, "Computer Science",
                    3, 3.5, 95, "Bachelor of Computer Forensics");
            Student diploma = new DiplomaStudent("Zaeff", "P002", 19, "IT",
                    2, 3.1, 88, "Diploma in Computer Science");

            StudentManager manager = new StudentManager();
            manager.addStudent(degree);
            manager.addStudent(diploma);

            JTextArea output = new JTextArea(24, 40);
            output.setEditable(false);
            JButton show = new JButton("Show Students");

            // Polymorphic method invoked from a GUI event handler
            show.addActionListener(e -> output.setText(manager.getAllDetails()));

            JFrame frame = new JFrame("Polymorphism Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new JScrollPane(output), BorderLayout.CENTER);
            frame.add(show, BorderLayout.SOUTH);
            frame.pack();
            frame.setVisible(true);
        });
    }
}
