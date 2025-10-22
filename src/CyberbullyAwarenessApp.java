/**CyberbullyAwarenessApp.java
 * Main class for executing all the classes within the app.
 * @author MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529*/
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List; // For List<Badge>

public class CyberbullyAwarenessApp extends JFrame {

    private final Color darkOrange = new Color(205, 83, 13);
    private final Color brightOrange = new Color(242, 178, 0);
    private final Color oliveGreen = new Color(83, 93, 39);
    private final Color lightGrayBackground = new Color(248, 249, 250);
    private final Color white = Color.white;
    // private JFrame appFrame; // This can be removed as 'this' JFrame is used
    private GamificationManager gamificationManager;
    private String currentUserId;

    // UI Components to update dynamically
    private JLabel QuizWhizPercent;
    private JLabel QuizWhizDesc; // To show actual overall progress
    private JLabel BadgesCount;
    private JLabel BadgesDesc; // To show a more relevant badge description

    public CyberbullyAwarenessApp() {
        gamificationManager = new GamificationManager();
        setTitle("CyberSafe");
        setSize(430, 932);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        setBackground(Color.white);

        // --- Prompt for User ID ---
        String inputId = JOptionPane.showInputDialog(this, "Please enter your User ID:", "Enter User ID", JOptionPane.PLAIN_MESSAGE);
        if (inputId == null || inputId.trim().isEmpty()) {
            currentUserId = "GuestUser";
            JOptionPane.showMessageDialog(this, "No User ID entered. You will be set as 'GuestUser'.", "Information", JOptionPane.INFORMATION_MESSAGE);
        } else {
            currentUserId = inputId.trim();
        }

        // Initialize UI components after setting up the main frame
        initComponents();
        updateDashboardData(); // Call this to populate initial user data

        // Add a window listener to update data when the window gains focus (e.g., returning from Quiz/Leaderboard)
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                updateDashboardData(); // Refresh data when this frame becomes active
            }
        });

        setVisible(true);
    }

    private void initComponents() {
        // Header panel
        JPanel header = new JPanel();
        header.setBackground(darkOrange);
        header.setPreferredSize(new Dimension(360, 70));
        header.setLayout(new BorderLayout());

        // Title label
        JLabel title = new JLabel("CyberSafe", SwingConstants.CENTER);
        title.setForeground(white);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.add(title, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

        // Main content panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(lightGrayBackground);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Welcome
        JLabel welcomeLabel = new JLabel("Welcome Back!");
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        welcomeLabel.setForeground(new Color(65, 74, 21));
        mainPanel.add(welcomeLabel);

        JLabel subWelcomeLabel = new JLabel("Stay safe and informed in your digital journey");
        subWelcomeLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subWelcomeLabel.setForeground(Color.DARK_GRAY);
        subWelcomeLabel.setBorder(new EmptyBorder(3, 0, 15, 0));
        mainPanel.add(subWelcomeLabel);

        // Scores panel with two boxes
        JPanel scorePanel = new JPanel();
        scorePanel.setLayout(new GridLayout(1, 2, 15, 0));
        scorePanel.setOpaque(false);

        // Quiz Whiz box (Yellow background)
        JPanel QuizWhizBox = new RoundedPanel(16, brightOrange);
        QuizWhizBox.setLayout(null);
        QuizWhizBox.setPreferredSize(new Dimension(150, 105));

        JLabel QuizWhizLabel = new JLabel("Quiz Whiz");
        QuizWhizLabel.setBounds(15, 10, 120, 20);
        QuizWhizLabel.setForeground(new Color(105, 73, 0));
        QuizWhizLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        QuizWhizBox.add(QuizWhizLabel);

        QuizWhizPercent = new JLabel("0%"); // Initialized, will be updated
        QuizWhizPercent.setBounds(15, 35, 100, 35);
        QuizWhizPercent.setFont(new Font("SansSerif", Font.BOLD, 26));
        QuizWhizPercent.setForeground(new Color(60, 40, 0));
        QuizWhizBox.add(QuizWhizPercent);

        QuizWhizDesc = new JLabel("Loading..."); // Initialized, will be updated
        QuizWhizDesc.setBounds(15, 70, 120, 20);
        QuizWhizDesc.setFont(new Font("SansSerif", Font.PLAIN, 12));
        QuizWhizDesc.setForeground(new Color(70, 50, 0));
        QuizWhizBox.add(QuizWhizDesc);

        scorePanel.add(QuizWhizBox);

        // Badgebox (Dark Orange background)
        JPanel BadgesBox = getBadgesBoxPanel(); // Renamed for clarity

        scorePanel.add(BadgesBox);

        mainPanel.add(scorePanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Quick Actions Section
        JLabel quickActionsTitle = new JLabel("Quick Actions");
        quickActionsTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
        quickActionsTitle.setForeground(new Color(65, 74, 21));
        quickActionsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(quickActionsTitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        JPanel quickActionsPanel = new RoundedPanel(12, white);
        quickActionsPanel.setLayout(new BoxLayout(quickActionsPanel, BoxLayout.Y_AXIS));
        quickActionsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        quickActionsPanel.setBorder(new EmptyBorder(8, 8, 8, 8));

        quickActionsPanel.add(createQuickActionItem(
                darkOrange, "\u2713",
                "LearningModule",
                "View Images and Images",
                "Learning"
        ));
        quickActionsPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        quickActionsPanel.add(createQuickActionItem(
                brightOrange, "\u2605",
                "Quiz Whiz",
                "Learn awareness through quiz",
                "Quiz"
        ));
        quickActionsPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        quickActionsPanel.add(createQuickActionItem(
                oliveGreen, "\u25A0",
                "Leaderboard",
                "Standing and badges",
                "Leaderboard"
        ));
        mainPanel.add(quickActionsPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        add(mainPanel, BorderLayout.CENTER);

        // Emergency Support Section
        JPanel emergencyPanel = new RoundedPanel(16, oliveGreen);
        emergencyPanel.setLayout(new BoxLayout(emergencyPanel, BoxLayout.Y_AXIS));
        emergencyPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        emergencyPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel emergencyTitle = new JLabel("Emergency Support");
        emergencyTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
        emergencyTitle.setForeground(white);
        emergencyTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        emergencyPanel.add(emergencyTitle);

        emergencyPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        JLabel emergencyDesc = new JLabel("<html>Need immediate help? Our support team is<br>available 24/7</html>");
        emergencyDesc.setFont(new Font("SansSerif", Font.PLAIN, 13));
        emergencyDesc.setForeground(white);
        emergencyDesc.setAlignmentX(Component.LEFT_ALIGNMENT);

        emergencyPanel.add(emergencyDesc);
        emergencyPanel.add(Box.createRigidArea(new Dimension(0, 12)));

        mainPanel.add(emergencyPanel);

        // Bottom navigation panel
        JPanel bottomNav = new JPanel();
        bottomNav.setPreferredSize(new Dimension(360, 60));
        bottomNav.setLayout(new GridLayout(1, 4));
        bottomNav.setBackground(white);
        bottomNav.setBorder(new MatteBorder(1, 0, 0, 0, new Color(230, 230, 230)));

        JButton Homebtn = new JButton("<html><center>\u2302<br>Home</center></html>");
        Homebtn.setFocusPainted(false);
        Homebtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        Homebtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        Homebtn.setForeground(darkOrange);
        Homebtn.setBorder(null);
        Homebtn.setContentAreaFilled(false);

        bottomNav.add(Homebtn);

        add(bottomNav, BorderLayout.SOUTH);
    }

    private JPanel getBadgesBoxPanel() { // Renamed from getJPanel for clarity
        JPanel BadgesBox = new RoundedPanel(16, darkOrange);
        BadgesBox.setLayout(null);
        BadgesBox.setPreferredSize(new Dimension(150, 105));

        JLabel BadgesLabel = new JLabel("Badges");
        BadgesLabel.setBounds(15, 10, 120, 20);
        BadgesLabel.setForeground(new Color(255, 200, 150));
        BadgesLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        BadgesBox.add(BadgesLabel);

        JLabel checkIcon = new JLabel("\u2713");
        checkIcon.setBounds(120, 8, 20, 20);
        checkIcon.setFont(new Font("SansSerif", Font.BOLD, 18));
        checkIcon.setForeground(Color.BLACK);
        BadgesBox.add(checkIcon);

        BadgesCount = new JLabel("0"); // Initialized, will be updated
        BadgesCount.setBounds(15, 35, 40, 35);
        BadgesCount.setFont(new Font("SansSerif", Font.BOLD, 26));
        BadgesCount.setForeground(new Color(180, 110, 45));
        BadgesBox.add(BadgesCount);

        BadgesDesc = new JLabel("Loading..."); // Initialized, will be updated
        BadgesDesc.setBounds(15, 70, 120, 20);
        BadgesDesc.setFont(new Font("SansSerif", Font.PLAIN, 12));
        BadgesDesc.setForeground(new Color(255, 220, 160));
        BadgesBox.add(BadgesDesc);
        return BadgesBox;
    }

    // Helper methods for creating quick action panel
    private JPanel createQuickActionItem(Color iconBg, String iconChar, String mainText, String subText, String navType) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(255, 255, 255));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(8, 8, 8, 8)));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JPanel iconPanel = new JPanel();
        iconPanel.setPreferredSize(new Dimension(38, 38));
        iconPanel.setBackground(iconBg);
        iconPanel.setLayout(new GridBagLayout());
        JLabel iconLabel = new JLabel(iconChar);
        iconLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        iconLabel.setForeground(Color.BLACK);
        iconPanel.add(iconLabel);

        panel.add(iconPanel, BorderLayout.WEST);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        JLabel mainLabel = new JLabel(mainText);
        mainLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        mainLabel.setForeground(new Color(65, 74, 21));
        JLabel subLabel = new JLabel(subText);
        subLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subLabel.setForeground(Color.GRAY);
        textPanel.add(mainLabel);
        textPanel.add(subLabel);
        textPanel.setBorder(new EmptyBorder(0, 10, 0, 0));

        panel.add(textPanel, BorderLayout.CENTER);

        JButton Gobtn = new JButton(">");
        Gobtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        Gobtn.setForeground(Color.GRAY);
        Gobtn.setBackground(Color.WHITE);
        Gobtn.setFocusable(false);
        Gobtn.setBorder(new EmptyBorder(0, 0, 0, 5));
        Gobtn.setHorizontalAlignment(SwingConstants.CENTER);
        Gobtn.setPreferredSize(new Dimension(20, 38));

        Gobtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nextSection(navType);
            }
        });

        panel.add(Gobtn, BorderLayout.EAST);

        return panel;
    }

    // Method to update the Quiz Whiz and Badges data on the main dashboard
    private void updateDashboardData() {
        // Update Quiz Whiz data
        // Corrected: Assuming gamificationManager.getUserScore(currentUserId) exists and returns UserScore
        UserScore currentUserProfile = gamificationManager.getUserScore(currentUserId);
        if (currentUserProfile != null) {
            // Corrected: Method name changed from getOverallProgress to getCurrentProgress
            double overallProgress = currentUserProfile.getCurrentProgress();
            QuizWhizPercent.setText(String.format("%.0f%%", overallProgress));

            String progressDesc;
            if (overallProgress >= 80) {
                progressDesc = "Great progress!";
            } else if (overallProgress >= 50) {
                progressDesc = "Keep up the work!";
            } else {
                progressDesc = "Start your journey!";
            }
            QuizWhizDesc.setText(progressDesc);

            // Update Badges data
            List<Badge> userBadges = gamificationManager.getUserBadges(currentUserId);
            BadgesCount.setText(String.valueOf(userBadges.size()));
            if (userBadges.isEmpty()) {
                BadgesDesc.setText("No badges yet");
            } else if (userBadges.size() == 1) {
                BadgesDesc.setText("1 badge earned");
            } else {
                BadgesDesc.setText(userBadges.size() + " badges earned");
            }
        } else {
            // Handle case where user profile might not be found (e.g., brand new user not yet saved)
            QuizWhizPercent.setText("0%");
            QuizWhizDesc.setText("No progress yet");
            BadgesCount.setText("0");
            BadgesDesc.setText("No badges yet");
        }
    }


    private void startQuiz() {
        QuizManager quizManager = new QuizManager(new DefaultFeedbackStrategy());
        // Pass the currentUserId to QuizUI
        QuizUI quizUI = new QuizUI(quizManager, gamificationManager, currentUserId);
        quizUI.frame.setVisible(true);
        this.setVisible(false);
        quizUI.frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                setVisible(true);
            }
        });
    }

    private void showLeaderboard() {
        JFrame leaderboardFrame = new JFrame("Leaderboard");
        leaderboardFrame.setSize(430, 932); // Consistent size with main app
        leaderboardFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        leaderboardFrame.setResizable(false);
        leaderboardFrame.setLocationRelativeTo(null);

        Leaderboard leaderboard = new Leaderboard();
        leaderboard.loadScoresFromFile("user_scores.txt");
        List<UserScore> scores = leaderboard.getSortedScores();

        String[] columnNames = {"User ID", "Points", "Badges"};
        Object[][] data = new Object[scores.size()][3];

        for (int i = 0; i < scores.size(); i++) {
            UserScore score = scores.get(i);
            data[i][0] = score.getUserId();
            data[i][1] = score.getTotalPoints();
            data[i][2] = score.getEarnedBadges();
        }

        JTable table = new JTable(data, columnNames);
        table.setEnabled(false);
        table.getTableHeader().setReorderingAllowed(false);
        JScrollPane scrollPane = new JScrollPane(table);

        leaderboardFrame.add(scrollPane);
        leaderboardFrame.setVisible(true);
    }

    private void nextSection(String navType)
    {
        switch (navType)
        {
            case "Learning":
                this.setVisible(false);
                SwingUtilities.invokeLater(() -> {
                    try {
                        LearningModule lm = new LearningModule();
                        lm.frame.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                setVisible(true);
                            }
                        });
                    } catch (Exception ex) {
                        System.out.println("Module error");
                        ex.printStackTrace(); // Added printStackTrace for better debugging
                        setVisible(true);
                    }
                });
                break;
            case "Quiz":
                startQuiz();
                break;
            case "Leaderboard":
                showLeaderboard();
                break;
        }
    }

    // Rounded panel helper class
    private static class RoundedPanel extends JPanel {
        private int radius;
        private Color backgroundColor;

        public RoundedPanel(int radius, Color bgColor) {
            super();
            this.radius = radius;
            this.backgroundColor = bgColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Dimension arcs = new Dimension(radius, radius);
            int width = getWidth();
            int height = getHeight();
            Graphics2D graphics = (Graphics2D) g;
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            graphics.setColor(backgroundColor);
            graphics.fillRoundRect(0, 0, width - 1, height - 1, arcs.width, arcs.height);

            graphics.setColor(backgroundColor.darker());
            graphics.drawRoundRect(0, 0, width - 1, height - 1, arcs.width, arcs.height);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CyberbullyAwarenessApp());
    }
}