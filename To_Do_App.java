import javax.swing.*;
import java.awt.*;
import java.awt.*;

public class To_Do_App {
    private DefaultListModel<String> taskModel;
    private JList<String> taskList;
    private JTextField taskField;

    public To_Do_App() {

        JFrame frame = new JFrame("To-Do List");
        frame.setBackground(Color.PINK);
        frame.setBounds(300, 150, 850, 600);
        frame.setFont(new Font("Tahoma", Font.ITALIC, 36));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);
        taskField = new JTextField(50);

        JButton addButton = new JButton("Add Task");
        JButton deleteButton = new JButton("Delete Task");

        addButton.setBackground(Color.GREEN);
        deleteButton.setBackground(Color.RED);
        taskField.setBounds(50, 50, 500, 50);
        taskField.setBackground(Color.LIGHT_GRAY);
        taskList.setBackground(Color.orange);

        addButton.addActionListener(e -> {
            String task = taskField.getText();
            if (!task.isEmpty()) {
                taskModel.addElement(task);
                taskField.setText("");

            }
            else {
                JOptionPane.showMessageDialog(frame, "Please enter a task.", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();
            if (selectedIndex != -1) {
                taskModel.remove(selectedIndex);
            }
            else {
                JOptionPane.showMessageDialog(frame, "Please select a task to delete.", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        JPanel panel = new JPanel();
        panel.add(taskField);
        panel.add(addButton);
        panel.add(deleteButton);
        panel.setBackground(Color.blue);

        frame.add(panel, BorderLayout.NORTH);
        frame.add(new JScrollPane(taskList), BorderLayout.CENTER);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(To_Do_App::new);
    }
}

