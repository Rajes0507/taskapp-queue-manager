import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class LoginScreen extends JFrame {

    private static final String USER_FILE = "users.txt";

    // Standardized Theme Colors (Matching TaskView)
    private static final Color COLOR_APP_BG = new Color(240, 243, 246);
    private static final Color COLOR_CARD_BG = Color.WHITE;
    private static final Color COLOR_TEAL_ACCENT = new Color(0, 105, 92);
    private static final Color COLOR_TEXT_DARK = new Color(30, 41, 59);
    private static final Color COLOR_TEXT_MUTED = new Color(100, 116, 139);
    private static final Color COLOR_INPUT_BORDER = new Color(226, 232, 240);
    private static final Color COLOR_ERROR = new Color(239, 68, 68);

    // Form Controls
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel statusLabel;
    private JButton loginButton;
    private JButton switchModeButton;
    private boolean registerMode = false;
    private final Map<String, String> users = new HashMap<>();

    public LoginScreen() {
        setTitle("TaskApp - Login");
        setSize(980, 660);
        setMinimumSize(new Dimension(900, 620));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        loadUsers();
        buildUI();
        setVisible(true);
    }

    private void buildUI() {
        JPanel mainLayout = new JPanel(new GridLayout(1, 2));
        mainLayout.setBackground(COLOR_APP_BG);
        mainLayout.setBorder(new EmptyBorder(0, 0, 0, 0));

        // Left gradient panel
        GradientPanel leftPanel = new GradientPanel(new Color(12, 102, 85), new Color(235, 247, 242));
        leftPanel.setLayout(new BorderLayout());
        leftPanel.setBorder(new EmptyBorder(60, 70, 60, 70));

        JLabel leftIcon = new JLabel("*", SwingConstants.LEFT);
        leftIcon.setFont(new Font("SansSerif", Font.BOLD, 36));
        leftIcon.setForeground(Color.WHITE);

        JLabel leftTitle = new JLabel("<html><div style='width:420px; line-height:1.1; font-size:28px; font-weight:bold;'>Build clarity<br>and stay productive</div></html>");
        leftTitle.setForeground(Color.WHITE);
        leftTitle.setBorder(new EmptyBorder(24, 0, 24, 0));

        JLabel leftText = new JLabel("<html><div style='width:420px; font-size:14px; line-height:1.7; color:#e8f9f0;'>Access tasks, notes, and projects in one clean hub with fast login and registration.</div></html>");
        leftText.setFont(new Font("SansSerif", Font.PLAIN, 14));
        leftText.setForeground(new Color(232, 249, 245));

        JPanel leftContent = new JPanel();
        leftContent.setOpaque(false);
        leftContent.setLayout(new BoxLayout(leftContent, BoxLayout.Y_AXIS));
        leftContent.add(leftIcon);
        leftContent.add(Box.createRigidArea(new Dimension(0, 32)));
        leftContent.add(leftTitle);
        leftContent.add(Box.createRigidArea(new Dimension(0, 18)));
        leftContent.add(leftText);
        leftContent.add(Box.createVerticalGlue());

        leftPanel.add(leftContent, BorderLayout.NORTH);

        // Right form panel
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(COLOR_APP_BG);
        rightPanel.setBorder(new EmptyBorder(0, 0, 0, 0));

        RoundedPanel card = new RoundedPanel(20, COLOR_CARD_BG);
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(40, 40, 40, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel logoLabel = new JLabel("TaskApp", SwingConstants.LEFT);
        logoLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        logoLabel.setForeground(COLOR_TEAL_ACCENT);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 8, 0);
        card.add(logoLabel, gbc);

        JLabel subtitle = new JLabel("Sign in to your account", SwingConstants.LEFT);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(COLOR_TEXT_MUTED);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 25, 0);
        card.add(subtitle, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(6, 0, 4, 0);
        card.add(styledLabel("Username"), gbc);

        usernameField = new JTextField();
        styleField(usernameField);
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 15, 0);
        card.add(usernameField, gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(6, 0, 4, 0);
        card.add(styledLabel("Password"), gbc);

        passwordField = new JPasswordField();
        styleField(passwordField);
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 15, 0);
        card.add(passwordField, gbc);

        statusLabel = new JLabel("Enter your login details.", SwingConstants.LEFT);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(COLOR_TEXT_MUTED);
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 18, 0);
        card.add(statusLabel, gbc);

        loginButton = new JButton("Log In");
        styleButton(loginButton);
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 10, 0);
        card.add(loginButton, gbc);

        switchModeButton = new JButton("New user? Register");
        switchModeButton.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        switchModeButton.setBackground(COLOR_CARD_BG);
        switchModeButton.setForeground(COLOR_TEAL_ACCENT);
        switchModeButton.setFont(new Font("SansSerif", Font.PLAIN, 12));
        switchModeButton.setOpaque(true);
        switchModeButton.setContentAreaFilled(false);
        switchModeButton.setBorderPainted(false);
        switchModeButton.setFocusPainted(false);
        switchModeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        switchModeButton.setPreferredSize(new Dimension(220, 28));
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(switchModeButton, gbc);

        loginButton.addActionListener(this::handleLogin);
        switchModeButton.addActionListener(e -> toggleMode());
        passwordField.addActionListener(this::handleLogin);

        rightPanel.add(card);

        mainLayout.add(leftPanel);
        mainLayout.add(rightPanel);

        setContentPane(mainLayout);
    }

    private JLabel styledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(COLOR_TEXT_DARK);
        return label;
    }

    private void styleField(JTextField field) {
        field.setBackground(Color.WHITE);
        field.setForeground(COLOR_TEXT_DARK);
        field.setCaretColor(COLOR_TEAL_ACCENT);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_INPUT_BORDER, 1),
                new EmptyBorder(8, 10, 8, 10)
        ));
    }

    private void styleButton(JButton button) {
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        button.setBackground(COLOR_TEAL_ACCENT);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(220, 38));
    }

    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setForeground(COLOR_ERROR);
            statusLabel.setText("Please fill in both fields.");
            return;
        }

        if (registerMode) {
            handleRegister(username, password);
        } else {
            handleSignIn(username, password);
        }
    }

    private void handleSignIn(String username, String password) {
        if (!users.containsKey(username)) {
            statusLabel.setForeground(COLOR_ERROR);
            statusLabel.setText("No account found. Please register first.");
            return;
        }

        if (!users.get(username).equals(password)) {
            statusLabel.setForeground(COLOR_ERROR);
            statusLabel.setText("Invalid username or password.");
            return;
        }

        statusLabel.setForeground(COLOR_TEAL_ACCENT);
        statusLabel.setText("Login successful!");
        onLoginSuccess(username);
    }

    private void handleRegister(String username, String password) {
        if (users.containsKey(username)) {
            statusLabel.setForeground(COLOR_ERROR);
            statusLabel.setText("Username already exists. Please choose another.");
            return;
        }

        saveUser(username, password);
        statusLabel.setForeground(COLOR_TEAL_ACCENT);
        statusLabel.setText("Registration complete. Logging in...");
        onLoginSuccess(username);
    }

    // Modern Screen Transition to the Queue Dashboard
    private void onLoginSuccess(String username) {
        Timer timer = new Timer(500, e -> {
            dispose(); // Close login window
            new TaskView(username).setVisible(true); // Passes the name to TaskView!
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void saveUser(String username, String password) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE, true))) {
            writer.write(username + "|" + password);
            writer.newLine();
            users.put(username, password);
        } catch (IOException ex) {
            System.out.println("Could not save to users.txt: " + ex.getMessage());
        }
    }

    private void loadUsers() {
        File file = new File(USER_FILE);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException ignored) {
            }
        }

        users.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length >= 2) {
                    users.put(parts[0].trim(), parts[1].trim());
                }
            }
        } catch (IOException ignored) {
        }
    }

    private void toggleMode() {
        registerMode = !registerMode;
        if (registerMode) {
            loginButton.setText("Register");
            switchModeButton.setText("Already have an account? Log in");
            statusLabel.setText("Register a new account.");
        } else {
            loginButton.setText("Log In");
            switchModeButton.setText("New user? Register");
            statusLabel.setText("Enter your login details.");
        }
    }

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

    private static class GradientPanel extends JPanel {
        private final Color startColor;
        private final Color endColor;

        public GradientPanel(Color startColor, Color endColor) {
            this.startColor = startColor;
            this.endColor = endColor;
            setOpaque(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint paint = new GradientPaint(0, 0, startColor, getWidth(), getHeight(), endColor);
            g2.setPaint(paint);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(LoginScreen::new);
    }
}