import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

public class ComponentsPanel extends JPanel {

    private final JComboBox<String> facultyBox =
            new JComboBox<>(new String[]{"Digital Marketing", "Economics", "IT"});
    private final JCheckBox dormitoryBox = new JCheckBox("Needs dormitory");
    private final JRadioButton fullTimeButton = new JRadioButton("Full-time", true);
    private final JRadioButton onlineButton = new JRadioButton("Online");
    private final JSpinner ageSpinner = new JSpinner(new SpinnerNumberModel(18, 16, 60, 1));
    private final JTextArea commentArea = new JTextArea(5, 30);
    private final JProgressBar progressBar = new JProgressBar(0, 100);

    public ComponentsPanel() {
        setLayout(new BorderLayout(0, 10));
        AppStyle.stylePage(this);

        JLabel title = new JLabel("Components");
        AppStyle.styleTitle(title);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Main info", createMainTab());
        tabs.addTab("Comment", createCommentTab());
        AppStyle.styleTabbedPane(tabs);

        JButton submitButton = new JButton("Submit");
        AppStyle.styleButton(submitButton);
        submitButton.addActionListener(e -> submit());

        AppStyle.styleProgressBar(progressBar);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 0));
        bottomPanel.add(progressBar, BorderLayout.CENTER);
        bottomPanel.add(submitButton, BorderLayout.EAST);
        AppStyle.styleCard(bottomPanel);

        add(title, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createMainTab() {
        AppStyle.styleComboBox(facultyBox);
        AppStyle.styleCheckBox(dormitoryBox);
        AppStyle.styleRadioButton(fullTimeButton);
        AppStyle.styleRadioButton(onlineButton);
        AppStyle.styleSpinner(ageSpinner);

        ButtonGroup studyGroup = new ButtonGroup();
        studyGroup.add(fullTimeButton);
        studyGroup.add(onlineButton);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        radioPanel.add(fullTimeButton);
        radioPanel.add(onlineButton);
        AppStyle.styleCard(radioPanel);

        JLabel facultyLabel = new JLabel("Faculty:");
        JLabel formLabel = new JLabel("Study form:");
        JLabel ageLabel = new JLabel("Age:");
        AppStyle.styleLabel(facultyLabel);
        AppStyle.styleLabel(formLabel);
        AppStyle.styleLabel(ageLabel);

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.add(facultyLabel);
        form.add(facultyBox);
        form.add(formLabel);
        form.add(radioPanel);
        form.add(ageLabel);
        form.add(ageSpinner);
        form.add(dormitoryBox);
        AppStyle.styleCard(form);

        JPanel tab = new JPanel(new BorderLayout());
        tab.add(form, BorderLayout.NORTH);
        AppStyle.styleCard(tab);
        return tab;
    }

    private JPanel createCommentTab() {
        commentArea.setLineWrap(true);
        commentArea.setWrapStyleWord(true);
        AppStyle.styleTextArea(commentArea);
        JScrollPane scrollPane = new JScrollPane(commentArea);
        AppStyle.styleScrollPane(scrollPane);

        JPanel tab = new JPanel(new BorderLayout());
        tab.add(scrollPane, BorderLayout.CENTER);
        AppStyle.styleCard(tab);
        return tab;
    }

    private void submit() {
        progressBar.setValue(100);

        String studyForm = fullTimeButton.isSelected() ? "Full-time" : "Online";
        String dormitory = dormitoryBox.isSelected() ? "Yes" : "No";

        String message = "Faculty: " + facultyBox.getSelectedItem()
                + "\nStudy form: " + studyForm
                + "\nAge: " + ageSpinner.getValue()
                + "\nDormitory: " + dormitory
                + "\nComment: " + commentArea.getText();

        JOptionPane.showMessageDialog(this, message, "Your data", JOptionPane.INFORMATION_MESSAGE);
    }
}
