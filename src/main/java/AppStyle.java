import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.JTableHeader;
import java.awt.Color;
import java.awt.Font;

public class AppStyle {

    // Colors
    public static final Color BACKGROUND = new Color(244, 246, 250);
    public static final Color PRIMARY = new Color(52, 101, 190);
    public static final Color TEXT = new Color(33, 37, 41);
    public static final Color SIDEBAR = new Color(33, 45, 70);
    public static final Color WHITE = Color.WHITE;

    // Fonts and sizes
    public static final Font TEXT_FONT = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);
    public static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 22);

    // Common style: font, text color, background
    private static void styleBase(JComponent component, Color background) {
        component.setFont(TEXT_FONT);
        component.setForeground(TEXT);
        component.setBackground(background);
    }

    public static void stylePage(JPanel panel) {
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    public static void styleSidebar(JPanel panel) {
        panel.setBackground(SIDEBAR);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    public static void styleCard(JPanel panel) {
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
    }

    public static void styleTitle(JLabel label) {
        label.setFont(TITLE_FONT);
        label.setForeground(TEXT);
    }

    public static void styleLabel(JLabel label) {
        label.setFont(TEXT_FONT);
        label.setForeground(TEXT);
    }

    public static void styleButton(JButton button) {
        button.setFont(BOLD_FONT);
        button.setBackground(PRIMARY);
        button.setForeground(WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
    }

    public static void styleSidebarButton(JButton button) {
        styleButton(button);
        button.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
    }

    public static void styleTable(JTable table) {
        styleBase(table, WHITE);
        table.setRowHeight(28);
        table.setSelectionBackground(PRIMARY);
        table.setSelectionForeground(WHITE);
        styleTableHeader(table.getTableHeader());
    }

    public static void styleTableHeader(JTableHeader header) {
        header.setFont(BOLD_FONT);
        header.setBackground(SIDEBAR);
        header.setForeground(WHITE);
    }

    public static void styleTextField(JTextField field) {
        styleBase(field, WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(PRIMARY),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
    }

    public static void styleComboBox(JComboBox<String> comboBox) {
        styleBase(comboBox, WHITE);
    }

    public static void styleCheckBox(JCheckBox checkBox) {
        styleBase(checkBox, WHITE);
    }

    public static void styleRadioButton(JRadioButton radioButton) {
        styleBase(radioButton, WHITE);
    }

    public static void styleSpinner(JSpinner spinner) {
        styleBase(spinner, WHITE);
        spinner.setBorder(BorderFactory.createLineBorder(PRIMARY));
    }

    public static void styleTextArea(JTextArea textArea) {
        styleBase(textArea, WHITE);
        textArea.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
    }

    public static void styleProgressBar(JProgressBar progressBar) {
        styleBase(progressBar, BACKGROUND);
        progressBar.setForeground(PRIMARY);
        progressBar.setStringPainted(true);
    }

    public static void styleTabbedPane(JTabbedPane tabbedPane) {
        styleBase(tabbedPane, BACKGROUND);
    }

    public static void styleScrollPane(JScrollPane scrollPane) {
        scrollPane.getViewport().setBackground(WHITE);
        scrollPane.setBorder(BorderFactory.createLineBorder(PRIMARY));
    }
}
