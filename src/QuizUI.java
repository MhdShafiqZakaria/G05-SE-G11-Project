// Implement by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class QuizUI
{
    private final QuizManager manager;
    private final GamificationManager gamificationManager;
    private final String userId;

    public JFrame frame;
    private JLabel questionLabel;
    private JPanel centerPanel;
    private JTextField answerField;
    private JPanel optionsPanel;
    private JButton submitButton, nextButton;
    private JLabel feedbackLabel;
    private ButtonGroup mcqGroup;
    private List<JRadioButton> mcqButtons;
    private int currentIndex = 0;

    public QuizUI(QuizManager manager, GamificationManager gamificationManager, String userId)
    {
        this.manager = manager;
        this.gamificationManager = gamificationManager;
        this.userId = userId;
        initComponents();
        displayQuestion();
    }

    private void initComponents() {
        frame = new JFrame("Education App");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // *** MODIFICATION START ***
        // Increased height to make it longer, and width for potentially longer lines.
        frame.setSize(450, 780); // Increased from 400x700 to 450x780
        // *** MODIFICATION END ***
        frame.setResizable(true); // Allow resizing
        frame.setLayout(new BorderLayout());

        JPanel root = new JPanel(new BorderLayout(10,10));
        root.setBorder(new EmptyBorder(15,15,15,15));
        root.setBackground(new Color(224, 255, 255)); // light cyan
        frame.add(root, BorderLayout.CENTER);

        // Question label
        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        questionLabel.setForeground(new Color(0,51,102));
        // Initial text for the label, will be updated in displayQuestion()
        questionLabel.setText("<html><p style='width:380px; text-align:center;'>Loading Question...</p></html>"); // Adjusted width for more space
        root.add(questionLabel, BorderLayout.NORTH);

        // Center area for MCQ or text
        centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(224,255,255));
        root.add(centerPanel, BorderLayout.CENTER);

        // South: feedback + buttons
        JPanel south = new JPanel(new BorderLayout(5,5));
        south.setBackground(new Color(224,255,255));

        feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        feedbackLabel.setForeground(new Color(0,153,0));
        south.add(feedbackLabel, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.setBackground(new Color(224,255,255));

        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        submitButton.setFocusable(false);
        submitButton.setBackground(new Color(0,153,153));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusPainted(false);
        submitButton.addActionListener(e -> onSubmit());
        btnPanel.add(submitButton);

        nextButton = new JButton("Next");
        nextButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nextButton.setFocusable(false);
        nextButton.setBackground(new Color(0,102,204));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFocusPainted(false);
        nextButton.setEnabled(false);
        nextButton.addActionListener(e -> onNext());
        btnPanel.add(nextButton);

        south.add(btnPanel, BorderLayout.SOUTH);
        frame.add(south, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null); // Center the frame on the screen
        frame.setVisible(true);
    }

    private void displayQuestion()
    {
        feedbackLabel.setText(" ");
        submitButton.setEnabled(true);
        nextButton.setEnabled(false);

        Question q = manager.getQuestion(currentIndex);
        String questionText = "[" + q.getQuestionType() + "] " + manager.getQuestionPrompt(currentIndex);
        // *** MODIFICATION START ***
        // Adjusted width in HTML for the question label to match the new frame width
        questionLabel.setText("<html><p style='width:380px; text-align:center;'>" + questionText + "</p></html>");
        // *** MODIFICATION END ***

        centerPanel.removeAll();

        if (q instanceof MCQQuestion)
        {
            MCQQuestion mcq = (MCQQuestion) q;
            mcqGroup = new ButtonGroup();
            mcqButtons = new ArrayList<>();
            optionsPanel = new JPanel(new GridLayout(0,1,5,5));
            optionsPanel.setBackground(new Color(224,255,255));

            for (String opt : mcq.getOptions())
            {
                JRadioButton rb = new JRadioButton(opt);
                rb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                rb.setFocusable(false);
                rb.setBackground(new Color(224,255,255));
                rb.setForeground(new Color(0,51,102));
                mcqGroup.add(rb);
                optionsPanel.add(rb);
                mcqButtons.add(rb);
            }
            // Keep JScrollPane for options panel to handle many/long options
            JScrollPane scrollPane = new JScrollPane(optionsPanel);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            scrollPane.setBorder(BorderFactory.createEmptyBorder());
            centerPanel.add(scrollPane, BorderLayout.CENTER);

        } else
        {
            answerField = new JTextField();
            answerField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            answerField.setBorder(BorderFactory.createLineBorder(new Color(0,153,153),2));
            centerPanel.add(answerField, BorderLayout.CENTER);
        }

        centerPanel.revalidate();
        centerPanel.repaint();
        frame.pack(); // Re-pack to adjust if preferred size changes after content update
        // After packing, ensure it doesn't shrink smaller than our desired size
        if (frame.getWidth() < 450 || frame.getHeight() < 780) {
            frame.setSize(Math.max(frame.getWidth(), 450), Math.max(frame.getHeight(), 780));
        }
    }

    private void onSubmit()
    {
        Question q = manager.getQuestion(currentIndex);
        String userAns = "";

        try
        {
            if (q instanceof MCQQuestion)
            {
                for (int i = 0; i < mcqButtons.size(); i++) {
                    if (mcqButtons.get(i).isSelected())
                    {
                        userAns = String.valueOf((char)('A'+i));
                        break;
                    }
                }
                if (userAns.isEmpty())
                    throw new InvalidAnswerException("Please select an option.");
            } else
            {
                if (answerField == null)
                    throw new IllegalStateException("Text field not available.");
                userAns = answerField.getText().trim();
                if (userAns.isEmpty())
                    throw new InvalidAnswerException("Answer cannot be blank.");
            }

            boolean correct = q.checkAnswer(userAns);
            feedbackLabel.setText(correct ? "✅ Correct!" : "❌ Incorrect!");
            if (correct) {
                manager.incrementCorrectCount();
                gamificationManager.updatePoints(userId, 100);
            }

            submitButton.setEnabled(false);
            nextButton.setEnabled(true);

        } catch (InvalidAnswerException ex)
        {
            feedbackLabel.setText("⚠️ " + ex.getMessage());
        }
    }

    private void onNext()
    {
        currentIndex++;
        if (currentIndex < manager.getTotalQuestions())
        {
            displayQuestion();
        } else
        {
            showFinal();
        }
    }

    private void showFinal()
    {
        System.out.println("Entering showFinal method.");
        frame.getContentPane().removeAll();
        frame.setLayout(new BorderLayout(10,10));
        System.out.println("Content pane cleared and layout set.");

        int total = manager.getTotalQuestions();
        int correct = manager.getCorrectCount();
        double pct = correct * 100.0 / total;
        String quizMsg = String.format("You scored %d/%d (%.1f%%) – %s",
                correct, total, pct,
                manager.getFeedbackMessage(pct));
        System.out.println("Quiz message calculated: " + quizMsg);

        gamificationManager.updateProgress(userId, 100.0, correct, total);
        System.out.println("GamificationManager.updateProgress called.");

        int userPoints = gamificationManager.getUserPoints(userId);
        List<Badge> userBadges = gamificationManager.getUserBadges(userId);
        List<UserScore> leaderboard = gamificationManager.getLeaderboard();
        System.out.println("Gamification data fetched. Points: " + userPoints + ", Badges: " + userBadges.size() + ", Leaderboard size: " + leaderboard.size());

        JPanel finalPanel = new JPanel();
        finalPanel.setLayout(new BoxLayout(finalPanel, BoxLayout.Y_AXIS));
        finalPanel.setBackground(new Color(224, 255, 255));
        finalPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        System.out.println("Final panel created.");

        JLabel quizResultLabel = new JLabel(quizMsg, SwingConstants.CENTER);
        quizResultLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        quizResultLabel.setForeground(new Color(0,51,102));
        quizResultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalPanel.add(quizResultLabel);
        finalPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JLabel pointsLabel = new JLabel("Your Total Points: " + userPoints, SwingConstants.CENTER);
        pointsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        pointsLabel.setForeground(new Color(0,102,51));
        pointsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalPanel.add(pointsLabel);
        finalPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel badgesHeader = new JLabel("Badges Earned:", SwingConstants.CENTER);
        badgesHeader.setFont(new Font("Segoe UI", Font.BOLD, 16));
        badgesHeader.setForeground(new Color(0,51,102));
        badgesHeader.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalPanel.add(badgesHeader);

        if (userBadges.isEmpty()) {
            JLabel noBadgesLabel = new JLabel("No badges earned yet. Keep going!", SwingConstants.CENTER);
            noBadgesLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
            noBadgesLabel.setForeground(new Color(102,102,102));
            noBadgesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            finalPanel.add(noBadgesLabel);
        } else {
            JPanel badgesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
            badgesPanel.setBackground(new Color(224, 255, 255));
            for (Badge badge : userBadges) {
                JLabel badgeLabel = new JLabel("<html><b>" + badge.getName() + "</b><br>" + badge.getDescription() + "</html>");
                badgeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
                badgeLabel.setForeground(new Color(0, 102, 102));
                badgeLabel.setBorder(BorderFactory.createLineBorder(new Color(0,153,153), 1));
                badgeLabel.setOpaque(true);
                badgeLabel.setBackground(new Color(240, 255, 255));
                badgeLabel.setHorizontalAlignment(SwingConstants.CENTER);
                badgeLabel.setVerticalAlignment(SwingConstants.CENTER);
                badgesPanel.add(badgeLabel);
            }
            finalPanel.add(badgesPanel);
        }
        finalPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JLabel leaderboardHeader = new JLabel("Leaderboard Top 5", SwingConstants.CENTER);
        leaderboardHeader.setFont(new Font("Segoe UI", Font.BOLD, 16));
        leaderboardHeader.setForeground(new Color(0,51,102));
        leaderboardHeader.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalPanel.add(leaderboardHeader);

        JTextArea leaderboardArea = new JTextArea(5, 30);
        leaderboardArea.setEditable(false);
        leaderboardArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        leaderboardArea.setBackground(new Color(240, 255, 255));
        leaderboardArea.setBorder(BorderFactory.createLineBorder(new Color(0,153,153), 1));

        StringBuilder lbText = new StringBuilder();
        int rank = 1;
        for (UserScore score : leaderboard.subList(0, Math.min(5, leaderboard.size()))) {
            lbText.append(String.format("%d. %-15s %d points%n", rank++, score.getUserId(), score.getTotalPoints()));
        }
        if (leaderboard.isEmpty()) {
            lbText.append("Leaderboard is empty. Be the first to score!");
        }
        leaderboardArea.setText(lbText.toString());
        JScrollPane scrollPane = new JScrollPane(leaderboardArea);
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        finalPanel.add(scrollPane);

        frame.getContentPane().add(finalPanel, BorderLayout.CENTER);

        JButton restartButton = new JButton("Restart Quiz");
        restartButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        restartButton.setBackground(new Color(0,102,204));
        restartButton.setForeground(Color.WHITE);
        restartButton.setFocusPainted(false);
        restartButton.addActionListener(e -> {
            frame.dispose();
            // Re-run main to start a new quiz instance (add your mechanism here)
        });
        JPanel restartPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        restartPanel.setBackground(new Color(224, 255, 255));
        restartPanel.add(restartButton);
        frame.getContentPane().add(restartPanel, BorderLayout.SOUTH);

        frame.revalidate();
        frame.repaint();
        frame.pack(); // Re-pack after all final components are added
        // Ensure it doesn't shrink smaller than our desired size after packing
        if (frame.getWidth() < 450 || frame.getHeight() < 780) {
            frame.setSize(Math.max(frame.getWidth(), 450), Math.max(frame.getHeight(), 780));
        }
        System.out.println("Frame revalidated and repainted. Exiting showFinal.");
    }
}