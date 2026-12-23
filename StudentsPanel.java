import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.Random;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {
                "ID",
                "Name",
                "Age",
                "Email",
                "Phone"
        };


        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        studentTable.setModel(model);
        model.addRow(new Object[]{"1", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"2", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"3", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"4", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"5", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"6", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"7", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"8", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"9", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"10", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"11", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"12", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"13", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"14", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"15", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"16", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"17", "Rahma", "20", "rahma@gmail.com", "010102039"});
        model.addRow(new Object[]{"18", "Rahma", "20", "rahma@gmail.com", "010102039"});



        addNewButton.addActionListener(e -> {
            String id = JOptionPane.showInputDialog("Enter Student ID:");
            String name = JOptionPane.showInputDialog("Enter Student Name:");
            String age = JOptionPane.showInputDialog("Enter Student Age:");
            String email = JOptionPane.showInputDialog("Enter Student Email:");
            String phone = JOptionPane.showInputDialog("Enter Student Phone:");

            if (id == null || name == null || age == null ||
                    email == null || phone == null) {
                return;
            }

            model.addRow(new Object[]{id, name, age, email, phone});
        });

        editButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a student");
                return;
            }

            String id = JOptionPane.showInputDialog("Enter Student ID:",
                    model.getValueAt(selectedRow, 0));

            String name = JOptionPane.showInputDialog("Enter Student Name:",
                    model.getValueAt(selectedRow, 1));

            String age = JOptionPane.showInputDialog("Enter Student Age:",
                    model.getValueAt(selectedRow, 2));

            String email = JOptionPane.showInputDialog("Enter Student Email:",
                    model.getValueAt(selectedRow, 3));

            String phone = JOptionPane.showInputDialog("Enter Student Phone:",
                    model.getValueAt(selectedRow, 4));

            if (id == null || name == null || age == null ||
                    email == null || phone == null) {
                return;
            }

            model.setValueAt(id, selectedRow, 0);
            model.setValueAt(name, selectedRow, 1);
            model.setValueAt(age, selectedRow, 2);
            model.setValueAt(email, selectedRow, 3);
            model.setValueAt(phone, selectedRow, 4);
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a student!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                model.removeRow(selectedRow);

                JOptionPane.showMessageDialog(this, "Student deleted successfully!");
            }
        });






        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
