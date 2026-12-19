import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class TaskDetailsDialog extends JDialog {

    private static final Color COLOR_APP_BG = new Color(240,243,246);
    private static final Color COLOR_CARD_BG = Color.WHITE;
    private static final Color COLOR_TEAL = new Color(0,105,92);
    private static final Color COLOR_TEXT = new Color(30,41,59);
    private static final Color COLOR_MUTED = new Color(100,116,139);

    public TaskDetailsDialog(TaskView owner, TaskView.Task task) {
        super(owner, "Task Details", true);

        setSize(520,650);
        setLocationRelativeTo(owner);
        setResizable(false);
        setUndecorated(true);

        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(COLOR_APP_BG);
        background.setBorder(new EmptyBorder(18,18,18,18));

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(COLOR_CARD_BG);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(220,220,220),1,true),
                new EmptyBorder(18,18,18,18)
        ));

        // Banner & Header
        TaskView.GradientBanner banner = new TaskView.GradientBanner(task.title);
        card.add(banner);
        card.add(Box.createRigidArea(new Dimension(0,18)));

        JLabel title = new JLabel(task.title);
        title.setFont(new Font("SansSerif",Font.BOLD,22));
        title.setForeground(COLOR_TEXT);
        card.add(title);
        card.add(Box.createRigidArea(new Dimension(0,6)));

        JLabel description = new JLabel(task.description);
        description.setForeground(COLOR_MUTED);
        description.setFont(new Font("SansSerif",Font.PLAIN,13));
        card.add(description);
        card.add(Box.createRigidArea(new Dimension(0,20)));
        card.add(new JSeparator());
        card.add(Box.createRigidArea(new Dimension(0,18)));

        // Details
        card.add(createInfoRow("Status", task.status));
        card.add(Box.createRigidArea(new Dimension(0,12)));
        card.add(createInfoRow("Priority", task.priority));
        card.add(Box.createRigidArea(new Dimension(0,12)));
        card.add(createInfoRow("Days Left", task.daysLeft));
        card.add(Box.createRigidArea(new Dimension(0,18)));

        // Progress
        JLabel progressTitle = new JLabel("Progress");
        progressTitle.setFont(new Font("SansSerif",Font.BOLD,13));
        progressTitle.setForeground(COLOR_TEXT);
        card.add(progressTitle);
        card.add(Box.createRigidArea(new Dimension(0,8)));

        JProgressBar progress = new JProgressBar(0, 100);
        progress.setValue(task.progress);
        progress.setForeground(COLOR_TEAL);
        progress.setBackground(new Color(230,230,230));
        progress.setPreferredSize(new Dimension(420,14));
        progress.setMaximumSize(new Dimension(Integer.MAX_VALUE,14));
        card.add(progress);
        card.add(Box.createRigidArea(new Dimension(0,6)));

        JLabel percent = new JLabel(task.progress + "% Completed");
        percent.setForeground(COLOR_MUTED);
        card.add(percent);

        card.add(Box.createVerticalGlue());
        card.add(new JSeparator());
        card.add(Box.createRigidArea(new Dimension(0,18)));

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1,2,10,0));
        buttonPanel.setOpaque(false);

        JButton editBtn = createButton("✏ Edit Task", COLOR_TEAL);
        JButton deleteBtn = createButton("🗑 Delete", new Color(220,53,69));

        // Trigger Edit Dialog
        editBtn.addActionListener(e -> {
            dispose(); // Close detail popup
            EditTaskDialog editDialog = new EditTaskDialog(owner, owner, task);
            editDialog.setVisible(true);
        });

        // Trigger Delete
        deleteBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this task?",
                "Delete Task",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                owner.deleteTask(task);
                dispose();
            }
        });

        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        card.add(buttonPanel);
        card.add(Box.createRigidArea(new Dimension(0,14)));

        JButton closeBtn = createButton("Close", Color.GRAY);
        closeBtn.addActionListener(e -> dispose());
        card.add(closeBtn);

        background.add(card);
        setContentPane(background);
    }

    private JPanel createInfoRow(String title, String value){
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);

        JLabel left = new JLabel(title);
        left.setFont(new Font("SansSerif",Font.BOLD,13));
        left.setForeground(COLOR_TEXT);

        JLabel right = new JLabel(value);
        right.setFont(new Font("SansSerif",Font.PLAIN,13));
        right.setForeground(COLOR_MUTED);

        row.add(left,BorderLayout.WEST);
        row.add(right,BorderLayout.EAST);
        return row;
    }

    private JButton createButton(String text, Color color){
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFont(new Font("SansSerif",Font.BOLD,13));
        btn.setPreferredSize(new Dimension(100,40));
        return btn;
    }
}