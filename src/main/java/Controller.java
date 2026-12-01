import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;

public class Controller {

    private final DAO dao = new DAO();
    private final JTable table;
    private final DefaultTableModel model;
    private final JTextField nameField;
    private final JTextField groupField;

    public Controller(JTable table, DefaultTableModel model,
                      JTextField nameField, JTextField groupField) {
        this.table = table;
        this.model = model;
        this.nameField = nameField;
        this.groupField = groupField;
    }

    public void load() {
        try {
            model.setRowCount(0);
            for (Student student : dao.getAll()) {
                model.addRow(new Object[]{student.getId(), student.getName(), student.getGroup()});
            }
        } catch (SQLException e) {
            showMessage("Database error: " + e.getMessage());
        }
    }

    public void add() {
        if (isInputEmpty()) {
            showMessage("Fill in Name and Group");
            return;
        }
        try {
            dao.insert(new Student(0, nameField.getText().trim(), groupField.getText().trim()));
            load();
            clearFields();
        } catch (SQLException e) {
            showMessage("Database error: " + e.getMessage());
        }
    }

    public void edit() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showMessage("Select a student in the table");
            return;
        }
        if (isInputEmpty()) {
            showMessage("Fill in Name and Group");
            return;
        }
        try {
            int id = (int) model.getValueAt(row, 0);
            dao.update(new Student(id, nameField.getText().trim(), groupField.getText().trim()));
            load();
            clearFields();
        } catch (SQLException e) {
            showMessage("Database error: " + e.getMessage());
        }
    }

    public void delete() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showMessage("Select a student in the table");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(table, "Delete this student?",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            int id = (int) model.getValueAt(row, 0);
            dao.delete(id);
            load();
            clearFields();
        } catch (SQLException e) {
            showMessage("Database error: " + e.getMessage());
        }
    }

    private boolean isInputEmpty() {
        return nameField.getText().trim().isEmpty() || groupField.getText().trim().isEmpty();
    }

    private void clearFields() {
        nameField.setText("");
        groupField.setText("");
    }

    private void showMessage(String text) {
        JOptionPane.showMessageDialog(table, text);
    }
}
