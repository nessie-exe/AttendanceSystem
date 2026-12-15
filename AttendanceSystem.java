import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AttendanceSystem {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Class Attendance");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel title = new JLabel("Student Attendance Register");
        JLabel nameLabel = new JLabel("Student Name:");
        JTextField nameField = new JTextField(18);
        JButton addButton = new JButton("Add Me");
        JButton clearButton = new JButton("Clear List");

        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> studentList = new JList<>(listModel);
        JScrollPane scroll = new JScrollPane(studentList);
        scroll.setPreferredSize(new Dimension(300, 180));

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();

                if (name.equals("")) {
                    JOptionPane.showMessageDialog(frame, "Please enter a name");
                } else {
                    int nextNumber = listModel.getSize() + 1;
                    listModel.addElement(nextNumber + ". " + name + " - Present");
                    nameField.setText("");
                }
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                listModel.clear();
            }
        });

        frame.add(title);
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(addButton);
        frame.add(scroll);
        frame.add(clearButton);

        frame.setVisible(true);
    }
}