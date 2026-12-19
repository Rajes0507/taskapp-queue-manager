import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class EditTaskDialog extends JDialog {
    private static final Color COLOR_APP_BG = new Color(240, 243, 246);
    private static final Color COLOR_CARD_BG = Color.WHITE;
    private static final Color COLOR_TEAL = new Color(0, 105, 92);
    private static final Color COLOR_TEXT = new Color(30, 41, 59);

    private final TaskView view;
    private final TaskView.Task task;

    private JTextField titleField;
    private JTextArea descriptionArea;
    private JComboBox<String> statusCombo;
    private JComboBox<String> priorityCombo;
    private JTextField progressField;
    private JTextField daysField;

    public EditTaskDialog(Window owner, TaskView view, TaskView.Task task) {
        super(owner, "Edit Task", ModalityType.APPLICATION_MODAL);
        this.view = view;
        this.task = task;

        setSize(520, 620);
        setLocationRelativeTo(owner);
        setResizable(false);
        setUndecorated(true);

        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(COLOR_APP_BG);
        background.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(COLOR_CARD_BG);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(18, 18, 18, 18)
        ));

        JLabel header = new JLabel("✏ Edit Task");
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.setForeground(COLOR_TEAL);
        header.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(header);
        card.add(Box.createRigidArea(new Dimension(0, 18)));

        card.add(createLabel("Task Title *"));
        titleField = new JTextField(task.title);
        titleField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        titleField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        card.add(titleField);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        card.add(createLabel("Description"));
        descriptionArea = new JTextArea(task.description);
        descriptionArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setRows(3);
        descriptionArea.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        descScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        descScroll.setPreferredSize(new Dimension(400, 80));
        card.add(descScroll);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        JPanel rowPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        rowPanel.setOpaque(false);
        rowPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setOpaque(false);
        statusPanel.add(createLabel("Status"), BorderLayout.NORTH);
        statusCombo = new JComboBox<>(new String[]{"To Do", "In Progress"});
        statusCombo.setSelectedItem(task.status);
        statusPanel.add(statusCombo, BorderLayout.CENTER);

        JPanel priorityPanel = new JPanel(new BorderLayout());
        priorityPanel.setOpaque(false);
        priorityPanel.add(createLabel("Priority"), BorderLayout.NORTH);
        priorityCombo = new JComboBox<>(new String[]{"High Priority", "Medium Priority", "Low Priority", "On Standby"});
        priorityCombo.setSelectedItem(task.priority);
        priorityPanel.add(priorityCombo, BorderLayout.CENTER);

        rowPanel.add(statusPanel);
        rowPanel.add(priorityPanel);
        card.add(rowPanel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        card.add(createLabel("Progress (%)"));
        progressField = new JTextField(String.valueOf(task.progress));
        progressField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        progressField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        card.add(progressField);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        card.add(createLabel("Days Left"));
        daysField = new JTextField(task.daysLeft);
        daysField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        daysField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        card.add(daysField);
        card.add(Box.createRigidArea(new Dimension(0, 18)));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        JButton saveBtn = createButton("💾 Save", COLOR_TEAL);
        JButton cancelBtn = createButton("Cancel", Color.GRAY);

        saveBtn.addActionListener(e -> saveTask());
        cancelBtn.addActionListener(e -> dispose());

        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        card.add(buttonPanel);

        background.add(card);
        setContentPane(background);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(COLOR_TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        return btn;
    }

    private void saveTask() {
        String title = titleField.getText().trim();
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a task title.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            titleField.requestFocus();
            return;
        }

        try {
            int progressValue = Integer.parseInt(progressField.getText().trim());

            // Directly update the task object
            task.title = title;
            task.description = descriptionArea.getText().trim();
            task.status = (String) statusCombo.getSelectedItem();
            task.priority = (String) priorityCombo.getSelectedItem();
            task.progress = progressValue;
            task.daysLeft = daysField.getText().trim();

            // Save to the logged-in user's file & refresh board
            view.saveTasksToTextFile();
            view.renderTasksOnBoard();

            JOptionPane.showMessageDialog(this, "Task updated successfully.");
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Progress must be a number.", "Validation", JOptionPane.WARNING_MESSAGE);
        }
    }
}