import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

public class Dashboard extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);

    public Dashboard() {
        setTitle("Student Management");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        contentPanel.add(createStudentsPanel(), "students");
        contentPanel.add(new ComponentsPanel(), "components");

        add(createSidebar(), BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JButton studentsButton = new JButton("Students");
        JButton componentsButton = new JButton("Components");
        AppStyle.styleSidebarButton(studentsButton);
        AppStyle.styleSidebarButton(componentsButton);

        studentsButton.addActionListener(e -> cardLayout.show(contentPanel, "students"));
        componentsButton.addActionListener(e -> cardLayout.show(contentPanel, "components"));

        JPanel buttons = new JPanel(new GridLayout(0, 1, 0, 10));
        buttons.add(studentsButton);
        buttons.add(componentsButton);
        AppStyle.styleSidebar(buttons);

        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.add(buttons, BorderLayout.NORTH);
        AppStyle.styleSidebar(sidebar);
        return sidebar;
    }

    private JPanel createStudentsPanel() {
        JLabel title = new JLabel("Students");
        AppStyle.styleTitle(title);

        String[] columns = {"ID", "Name", "Group"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        AppStyle.styleTable(table);
        JScrollPane scrollPane = new JScrollPane(table);
        AppStyle.styleScrollPane(scrollPane);

        JTextField nameField = new JTextField(15);
        JTextField groupField = new JTextField(10);
        AppStyle.styleTextField(nameField);
        AppStyle.styleTextField(groupField);

        JLabel nameLabel = new JLabel("Name:");
        JLabel groupLabel = new JLabel("Group:");
        AppStyle.styleLabel(nameLabel);
        AppStyle.styleLabel(groupLabel);

        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton refreshButton = new JButton("Refresh");
        AppStyle.styleButton(addButton);
        AppStyle.styleButton(editButton);
        AppStyle.styleButton(deleteButton);
        AppStyle.styleButton(refreshButton);

        Controller controller = new Controller(table, model, nameField, groupField);

        addButton.addActionListener(e -> controller.add());
        editButton.addActionListener(e -> controller.edit());
        deleteButton.addActionListener(e -> controller.delete());
        refreshButton.addActionListener(e -> controller.load());

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                nameField.setText(model.getValueAt(row, 1).toString());
                groupField.setText(model.getValueAt(row, 2).toString());
            }
        });

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(groupLabel);
        inputPanel.add(groupField);
        AppStyle.styleCard(inputPanel);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        AppStyle.styleCard(buttonPanel);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1));
        bottomPanel.add(inputPanel);
        bottomPanel.add(buttonPanel);

        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        AppStyle.stylePage(panel);

        controller.load();
        return panel;
    }
}
