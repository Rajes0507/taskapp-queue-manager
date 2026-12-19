import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class TaskView extends JFrame {

    // Theme Colors (Matching Taskero UI)
    private static final Color COLOR_APP_BG = new Color(240, 243, 246);
    private static final Color COLOR_SIDEBAR_BG = Color.WHITE;
    private static final Color COLOR_COLUMN_BG = new Color(234, 238, 243);
    private static final Color COLOR_CARD_BG = Color.WHITE;
    private static final Color COLOR_TEAL_ACCENT = new Color(0, 105, 92);
    private static final Color COLOR_TEXT_DARK = new Color(30, 41, 59);
    private static final Color COLOR_TEXT_MUTED = new Color(100, 116, 139);
    // Chua Zheng Heng added color for Dequeue
    private static final Color COLOR_DANGER = new Color(220, 53, 69);

    // Dynamic User Variables
    private final String dataFile;
    private final String username;
    
    private List<Task> taskList = new ArrayList<>();
    private TaskStack recentlyViewed = new TaskStack(); 
    // Chua Zheng Heng added for Dequeue
    private Queue taskQueue = new Queue();

    // Board Column Panels
    private JPanel toDoColumn;
    private JPanel inProgressColumn;

    // Overloaded constructor just in case it is launched directly
    public TaskView() {
        this("Demo User"); 
    }

    // New Constructor that receives the login name
    public TaskView(String username) {
        this.username = username;
        // Dynamically create a specific file for this user (e.g. "damien_tasks.txt")
        this.dataFile = username.replaceAll("\\s+", "_").toLowerCase() + "_tasks.txt";
        
        setTitle("TaskApp - Task Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 720);
        setLocationRelativeTo(null);

        // Load tasks from text file 
        loadTasksFromTextFile();

        // Main Layout Setup
        JPanel mainLayout = new JPanel(new BorderLayout());
        mainLayout.setBackground(COLOR_APP_BG);

        // Left Sidebar & Right Content Area
        mainLayout.add(createSidebarPanel(), BorderLayout.WEST);
        mainLayout.add(createMainContentPanel(), BorderLayout.CENTER);

        setContentPane(mainLayout);
    }

    // 1. SIDEBAR PANEL
    private JPanel createSidebarPanel() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(COLOR_SIDEBAR_BG);
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Logo Header
        JLabel logoLabel = new JLabel("TaskApp");
        logoLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        logoLabel.setForeground(COLOR_TEAL_ACCENT);

        // User Profile Card
        JPanel userPanel = new JPanel(new BorderLayout(8, 0));
        userPanel.setOpaque(false);
        userPanel.setMaximumSize(new Dimension(200, 40));

        JLabel userAvatar = new JLabel("👤", SwingConstants.CENTER);
        userAvatar.setFont(new Font("SansSerif", Font.PLAIN, 20));

        // Updates sidebar to show the logged-in name!
        JLabel userNameLabel = new JLabel("<html><b>" + username + "</b><br><font color='#888888' size='2'>User Account</font></html>");
        userNameLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        userPanel.add(userAvatar, BorderLayout.WEST);
        userPanel.add(userNameLabel, BorderLayout.CENTER);

        // Navigation Sections
        sidebar.add(logoLabel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        sidebar.add(userPanel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 25)));

        // Pages Section
        sidebar.add(createSectionTitle("PAGED"));
        sidebar.add(createNavItem("Dashboard", false));
        sidebar.add(createNavItem("Tasks", true)); // Active item
        sidebar.add(createNavItem("Teams", false));
        sidebar.add(createNavItem("Messages", false));
        sidebar.add(createNavItem("Calendar", false));

        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        // Labels Section
        sidebar.add(createSectionTitle("LABELS"));
        sidebar.add(createLabelItem("High Priority", new Color(239, 68, 68)));
        sidebar.add(createLabelItem("Medium Priority", new Color(249, 115, 22)));
        sidebar.add(createLabelItem("Low Priority", new Color(234, 179, 8)));
        sidebar.add(createLabelItem("On Standby", new Color(34, 197, 94)));

        return sidebar;
    }

    private JLabel createSectionTitle(String title) {
        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 10));
        lbl.setForeground(COLOR_TEXT_MUTED);
        lbl.setBorder(new EmptyBorder(8, 0, 8, 0));
        return lbl;
    }

    private JPanel createNavItem(String name, boolean isActive) {
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        item.setOpaque(true);
        item.setMaximumSize(new Dimension(200, 32));

        if (isActive) {
            item.setBackground(new Color(224, 242, 241)); // Light teal highlight
        } else {
            item.setBackground(COLOR_SIDEBAR_BG);
        }

        JLabel lbl = new JLabel(name);
        lbl.setFont(new Font("SansSerif", isActive ? Font.BOLD : Font.PLAIN, 13));
        lbl.setForeground(isActive ? COLOR_TEAL_ACCENT : COLOR_TEXT_DARK);
        item.add(lbl);

        return item;
    }

    private JLabel createLabelItem(String name, Color dotColor) {
        JLabel lbl = new JLabel(name, createDotIcon(dotColor), SwingConstants.LEFT);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lbl.setForeground(COLOR_TEXT_DARK);
        lbl.setBorder(new EmptyBorder(4, 8, 4, 0));
        return lbl;
    }

    private ImageIcon createDotIcon(Color dotColor) {
        BufferedImage img = new BufferedImage(10, 10, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(dotColor);
        g2.fillOval(1, 1, 8, 8);
        g2.dispose();
        return new ImageIcon(img);
    }

    private Color getPriorityColor(String priority) {
        if (priority == null) {
            return COLOR_TEXT_MUTED;
        }

        switch (priority.toLowerCase()) {
            case "high priority":
                return new Color(239, 68, 68);
            case "medium priority":
                return new Color(249, 115, 22);
            case "low priority":
                return new Color(234, 179, 8);
            case "on standby":
                return new Color(34, 197, 94);
            default:
                return COLOR_TEAL_ACCENT;
        }
    }

    // 2. MAIN CONTENT AREA
    private JPanel createMainContentPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setOpaque(false);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // --- Top Bar (Title & Actions) ---
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);

        JLabel pageTitle = new JLabel("Team tasks");
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        pageTitle.setForeground(COLOR_TEXT_DARK);

        JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightActions.setOpaque(false);

        JTextField searchField = new JTextField("🔍 Search", 12);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JButton createBtn = new JButton("+ Create Task");
        createBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        createBtn.setBackground(COLOR_TEAL_ACCENT);
        createBtn.setForeground(Color.WHITE);
        createBtn.setOpaque(true);
        createBtn.setContentAreaFilled(true);
        createBtn.setBorderPainted(false);
        createBtn.setFocusPainted(false);
        createBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        createBtn.setMargin(new Insets(8, 14, 8, 14));
        createBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
        // Chua Zheng Heng enqueue actionlistener 
        createBtn.addActionListener(e -> handleEnqueueTask());

        JButton startBtn = new JButton("▶ Start Task");
        startBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        startBtn.setBackground(COLOR_TEAL_ACCENT);
        startBtn.setForeground(Color.WHITE);
        startBtn.setOpaque(true);
        startBtn.setContentAreaFilled(true);
        startBtn.setBorderPainted(false);
        startBtn.setFocusPainted(false);
        startBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        startBtn.setMargin(new Insets(8, 14, 8, 14));
        startBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
        startBtn.addActionListener(e -> handleStartNextTask()); // Call new handler
        
        rightActions.add(searchField);
        rightActions.add(createBtn);
        // Chua Zheng Heng added dequeue
        rightActions.add(startBtn);

        topBar.add(pageTitle, BorderLayout.WEST);
        topBar.add(rightActions, BorderLayout.EAST);

        mainPanel.add(topBar, BorderLayout.NORTH);

        // --- Board Section (2 Kanban Columns) ---
        JPanel boardContainer = new JPanel(new GridLayout(1, 2, 15, 0));
        boardContainer.setOpaque(false);
        boardContainer.setBorder(new EmptyBorder(20, 0, 0, 0));
        toDoColumn = createColumnPanel("To Do");
        inProgressColumn = createColumnPanel("In Progress");
        boardContainer.add(toDoColumn);
        boardContainer.add(inProgressColumn);

        // Populate board with loaded tasks
        renderTasksOnBoard();

        mainPanel.add(boardContainer, BorderLayout.CENTER);

        return mainPanel;
    }
      
    // Chua Zheng Heng enqueue function
    private void handleEnqueueTask() {
        if (taskQueue.isFull()) {
            JOptionPane.showMessageDialog(this,
                    "Queue Overflow! Cannot add more tasks.",
                    "Queue Limit Reached",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String taskTitle = JOptionPane.showInputDialog(this,
                "Enter new Task Title:",
                "Create Task",
                JOptionPane.PLAIN_MESSAGE);

        if (taskTitle != null && !taskTitle.trim().isEmpty()) {
            Task newTask = new Task(
                    taskTitle.trim(),
                    "New queued item",
                    "To Do",
                    "Medium Priority",
                    0,
                    "7 days left"
            );

            taskQueue.enqueue(newTask);
            taskList.add(newTask);
            saveTasksToTextFile();
            renderTasksOnBoard();

            JOptionPane.showMessageDialog(this,
                    "Task Enqueued: \"" + newTask.title + "\"",
                    "Enqueue Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Chua Zheng Heng's Dequeue function
    private void handleStartNextTask() {
        if (taskQueue.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Queue Underflow! No pending tasks in To Do.",
                    "Queue Empty",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 1. Dequeue the oldest task from Queue (FIFO)
        Task startingTask = (Task) taskQueue.dequeue();

        // 2. Change status to "In Progress"
        startingTask.status = "In Progress";

        // 3. Move it to the front of taskList so it appears at top of In Progress column
        taskList.remove(startingTask);
        taskList.add(0, startingTask);

        // 4. Save to text file & re-render GUI board
        saveTasksToTextFile();
        renderTasksOnBoard();

        JOptionPane.showMessageDialog(this,
                "Moved to In Progress: \"" + startingTask.title + "\"",
                "Task Started",
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    private JPanel createColumnPanel(String columnName) {
        RoundedPanel col = new RoundedPanel(16, COLOR_COLUMN_BG);
        col.setLayout(new BorderLayout());
        col.setBorder(new EmptyBorder(12, 12, 12, 12));

        // Column Header
        JLabel header = new JLabel(columnName);
        header.setFont(new Font("SansSerif", Font.BOLD, 14));
        header.setForeground(COLOR_TEXT_DARK);
        header.setBorder(new EmptyBorder(0, 4, 10, 4));

        // Scrollable List Container for Cards
        JPanel cardListContainer = new JPanel();
        cardListContainer.setLayout(new BoxLayout(cardListContainer, BoxLayout.Y_AXIS));
        cardListContainer.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(cardListContainer);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(10);

        col.add(header, BorderLayout.NORTH);
        col.add(scrollPane, BorderLayout.CENTER);

        return col;
    }

    // 3. TASK CARD RENDERING
    public void renderTasksOnBoard() {
        // Clear columns
        getCardContainer(toDoColumn).removeAll();
        getCardContainer(inProgressColumn).removeAll();

        for (Task task : taskList) {
            JPanel card = createCardComponent(task);

            if ("To Do".equalsIgnoreCase(task.status)) {
                getCardContainer(toDoColumn).add(card);
                getCardContainer(toDoColumn).add(Box.createRigidArea(new Dimension(0, 10)));
            } else if ("In Progress".equalsIgnoreCase(task.status)) {
                getCardContainer(inProgressColumn).add(card);
                getCardContainer(inProgressColumn).add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }

        revalidate();
        repaint();
    }

    private JPanel getCardContainer(JPanel columnPanel) {
        JScrollPane sp = (JScrollPane) columnPanel.getComponent(1);
        return (JPanel) sp.getViewport().getView();
    }

    private JPanel createCardComponent(Task task) {
        RoundedPanel card = new RoundedPanel(12, COLOR_CARD_BG);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(12, 12, 12, 12));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        GradientBanner banner = new GradientBanner(task.title);
        card.add(banner);
        card.add(Box.createRigidArea(new Dimension(0,12)));

        // Task Title
        JLabel title = new JLabel(task.title);
        JLabel description = new JLabel(task.description);
        description.setForeground(COLOR_TEXT_MUTED);
        description.setFont(new Font("SansSerif",Font.PLAIN,11));
        description.setBorder(new EmptyBorder(4,0,8,0));
        title.setFont(new Font("SansSerif", Font.BOLD, 13));
        title.setForeground(COLOR_TEXT_DARK);

        // Tags / Info Row
        JPanel infoRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        infoRow.setOpaque(false);
        infoRow.setBorder(new EmptyBorder(8, 0, 8, 0));

        JLabel priorityTag = new JLabel(task.priority, createDotIcon(getPriorityColor(task.priority)), SwingConstants.LEFT);
        priorityTag.setOpaque(true);
        priorityTag.setBackground(new Color(241, 245, 249));
        priorityTag.setForeground(COLOR_TEXT_DARK);
        priorityTag.setFont(new Font("SansSerif", Font.PLAIN, 10));

        JLabel daysTag = new JLabel("⏳ " + task.daysLeft);
        daysTag.setFont(new Font("SansSerif", Font.PLAIN, 11));
        daysTag.setForeground(COLOR_TEXT_MUTED);

        infoRow.add(priorityTag);
        infoRow.add(daysTag);

        // Progress Bar
        JProgressBar progress = new JProgressBar(0, 100);
        progress.setValue(task.progress);
        progress.setPreferredSize(new Dimension(150, 6));
        progress.setForeground(COLOR_TEAL_ACCENT);

        card.add(title);
        card.add(description);
        card.add(infoRow);
        card.add(progress);

        // Click listener to prompt edit / view detail
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                recentlyViewed.push(task);
            
                // 2. Move this task to the front of taskList so it renders at the top
                taskList.remove(task);
                taskList.add(0, task);
                
                // 3. Save order & re-render board immediately!
                saveTasksToTextFile();
                renderTasksOnBoard();

                // 4. Open the details dialog
                TaskDetailsDialog dialog = new TaskDetailsDialog(TaskView.this, task);
                dialog.setVisible(true);
            }
        });

        return card;
    }

    // 4. TEXT FILE DATA MANAGEMENT
    private void loadTasksFromTextFile() {
        File file = new File(dataFile);

        // If specific user's file doesn't exist, create it
        if (!file.exists()) {
            createDefaultTextDataFile();
        }

        taskList.clear();
        taskQueue = new Queue(); // Chua Zheng Heng's Queue 

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length >= 6) {
                    Task task = new Task(
                            parts[0].trim(), // Title
                            parts[1].trim(), // Description
                            parts[2].trim(), // Status
                            parts[3].trim(), // Priority
                            Integer.parseInt(parts[4].trim()), // Progress
                            parts[5].trim()  // Days Left
                    );
                    taskList.add(task);
                    if ("To Do".equalsIgnoreCase(task.status) && !taskQueue.isFull()) {
                        taskQueue.enqueue(task);
                    } // Chua Zheng Heng's enqueue
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void createDefaultTextDataFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFile))) {
            writer.write("");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Save task back to text file helper
    public void saveTasksToTextFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFile))) {
            for (Task t : taskList) {
                writer.write(String.format("%s;%s;%s;%s;%d;%s\n",
                        t.title, t.description, t.status, t.priority, t.progress, t.daysLeft));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Task Model Class
    public static class Task {
        public String title;
        public String description;
        public String status;
        public String priority;
        public int progress;
        public String daysLeft;

        public Task(String title, String description, String status, String priority, int progress, String daysLeft) {
            this.title = title;
            this.description = description;
            this.status = status;
            this.priority = priority;
            this.progress = progress;
            this.daysLeft = daysLeft;
        }
    }

    public static class GradientBanner extends JPanel {

        private static final Color[][] GRADIENTS = {
            {new Color(52, 211, 153), new Color(6, 182, 212)},     // Emerald → Cyan
            {new Color(59, 130, 246), new Color(147, 197, 253)},   // Blue
            {new Color(168, 85, 247), new Color(236, 72, 153)},    // Purple → Pink
            {new Color(251, 146, 60), new Color(250, 204, 21)},    // Orange → Yellow
            {new Color(20, 184, 166), new Color(45, 212, 191)},    // Teal
            {new Color(99, 102, 241), new Color(129, 140, 248)}    // Indigo
        };

        private Color startColor;
        private Color endColor;

        public GradientBanner(String seed) {

            int index = Math.abs(seed.hashCode()) % GRADIENTS.length;

            startColor = GRADIENTS[index][0];
            endColor = GRADIENTS[index][1];

            setPreferredSize(new Dimension(250,90));
            setMaximumSize(new Dimension(Integer.MAX_VALUE,90));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2=(Graphics2D)g.create();

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            GradientPaint gp = new GradientPaint(
                    0,0,startColor,
                    getWidth(),getHeight(),endColor);

            g2.setPaint(gp);

            g2.fillRoundRect(0,0,getWidth(),getHeight(),12,12);

            g2.dispose();

        }
    }
    
    // Chua Zheng Heng's delete button method
    public void deleteTask(Task task) {
        taskList.remove(task);      // 1. Remove task from memory
        saveTasksToTextFile();      // 2. Save updated list to tasks.txt
        renderTasksOnBoard();       // 3. Immediately re-render GUI board
    }

    // CUSTOM ROUNDED PANEL CLASS
    private static class RoundedPanel extends JPanel {
        private final int cornerRadius;
        private final Color backgroundColor;

        public RoundedPanel(int radius, Color bgColor) {
            this.cornerRadius = radius;
            this.backgroundColor = bgColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(backgroundColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
            g2.dispose();
        }
    }

    // Main Method to Run Application
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new TaskView().setVisible(true);
        });
    }
}