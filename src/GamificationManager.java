// GamificationManager.java
// This is the core class implementing IGamification, managing all gamification logic.
// Implement by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GamificationManager implements IGamification {

    // --- ATTRIBUTES ---
    // Stores each user's gamification data, keyed by userId for quick access.
    private Map<String, UserScore> userScores;
    // List of all predefined badges available in the system.
    private List<Badge> availableBadges;
    // An instance of the Leaderboard class to manage score persistence and ranking.
    private Leaderboard leaderboard;
    // File name for storing leaderboard data
    private static final String LEADERBOARD_FILE = "user_scores.txt";

    // --- CONSTRUCTOR ---
    /**
     * Constructs a new GamificationManager.
     * Initializes user scores, loads available badges, and initializes the leaderboard.
     * It also attempts to load existing scores from a file.
     */
    public GamificationManager() {
        this.userScores = new HashMap<>();
        this.availableBadges = new ArrayList<>();
        this.leaderboard = new Leaderboard();

        loadInitialBadges(); // Populate the list of available badges
        System.out.println("GamificationManager: Attempting to load scores from " + LEADERBOARD_FILE);
        leaderboard.loadScoresFromFile(LEADERBOARD_FILE); // Load existing scores from file

        // After loading, ensure userScores map is populated with loaded data for efficient access
        for(UserScore loadedScore : leaderboard.getSortedScores()) {
            userScores.put(loadedScore.getUserId(), loadedScore);
        }
        System.out.println("GamificationManager: Initialized with " + userScores.size() + " users.");
    }

    // --- PUBLIC METHODS (Implementing IGamification and providing GUI data) ---

    /**
     * @Override annotation ensures that this method implements a method from the IGamification interface.
     * Updates a user's total points. Also triggers badge checks and saves data.
     * @param userId The ID of the user.
     * @param points The points to add.
     */
    @Override
    public void updatePoints(String userId, int points) {
        initializeUser(userId); // Ensure user exists in userScores map
        UserScore user = userScores.get(userId);
        user.addPoints(points); // Update points in UserScore object
        leaderboard.addOrUpdateScore(user); // Update leaderboard's internal map
        leaderboard.saveScoresToFile(LEADERBOARD_FILE); // Save all scores after changes
        System.out.println(userId + " points updated to: " + user.getTotalPoints() + ". Data saved.");
    }

    /**
     * @Override annotation ensures that this method implements a method from the IGamification interface.
     * Awards a specific badge to a user if they haven't earned it already.
     * @param userId The ID of the user.
     * @param badgeName The name of the badge to award.
     */
    @Override
    public void awardBadge(String userId, String badgeName) {
        initializeUser(userId);
        UserScore user = userScores.get(userId);
        // Find the badge in the available badges list
        Badge badgeToAward = availableBadges.stream()
                                             .filter(b -> b.getName().equalsIgnoreCase(badgeName))
                                             .findFirst()
                                             .orElse(null);

        if (badgeToAward != null) {
            user.addBadge(badgeToAward); // Add badge to user's earned badges
            leaderboard.addOrUpdateScore(user); // Update leaderboard's internal map
            leaderboard.saveScoresToFile(LEADERBOARD_FILE); // Save all scores after changes
            System.out.println(userId + " has been awarded the '" + badgeName + "' badge. Data saved.");
        } else {
            System.err.println("Badge '" + badgeName + "' not found in available badges.");
        }
    }

    /**
     * @Override annotation ensures that this method implements a method from the IGamification interface.
     * Updates a user's progress and checks for badges based on quiz performance.
     * @param userId The ID of the user.
     * @param overallProgress A double value representing the user's overall progress (e.g., between 0.0 and 100).
     * @param quizCorrectAnswers The number of questions the user got correct in the *most recently completed quiz*.
     * @param quizTotalQuestions The total number of questions in the *most recently completed quiz*.
     */
    @Override
    public void updateProgress(String userId, double overallProgress, int quizCorrectAnswers, int quizTotalQuestions) {
        initializeUser(userId);
        UserScore user = userScores.get(userId);
        user.setProgress(overallProgress); // Update overall progress in UserScore object
        leaderboard.addOrUpdateScore(user); // Update leaderboard's internal map

        // Check badge criteria, including the quiz-specific performance
        checkBadgeCriteria(userId, quizCorrectAnswers, quizTotalQuestions);

        leaderboard.saveScoresToFile(LEADERBOARD_FILE); // Save all scores after changes
        System.out.println(userId + " overall progress updated to: " + String.format("%.2f", user.getCurrentProgress()) + "%. Data saved.");
    }

    /**
     * @Override annotation ensures that this method implements a method from the IGamification interface.
     * Retrieves the current sorted leaderboard.
     * @return A list of UserScore objects representing the leaderboard.
     */
    @Override
    public List<UserScore> getLeaderboard() {
        return leaderboard.getSortedScores();
    }

    // --- GUI Data Retrieval Methods ---

    /**
     * Retrieves the UserScore object for a given user.
     * This method ensures the user is initialized before returning their score profile.
     * @param userId The ID of the user.
     * @return The UserScore object for the user.
     */
    public UserScore getUserScore(String userId) {
        initializeUser(userId);
        return userScores.get(userId);
    }

    /**
     * Retrieves the total points for a given user.
     * @param userId The ID of the user.
     * @return The total points of the user, or 0 if user not found.
     */
    public int getUserPoints(String userId) {
        UserScore user = userScores.get(userId);
        return (user != null) ? user.getTotalPoints() : 0;
    }

    /**
     * Retrieves the list of badges earned by a given user.
     * @param userId The ID of the user.
     * @return A list of Badge objects earned by the user, or an empty list if user not found.
     */
    public List<Badge> getUserBadges(String userId) {
        UserScore user = userScores.get(userId);
        return (user != null) ? user.getEarnedBadges() : new ArrayList<>();
    }

    /**
     * Retrieves the current progress of a given user.
     * @param userId The ID of the user.
     * @return The current progress of the user, or 0.0 if user not found.
     */
    public double getUserProgress(String userId) {
        UserScore user = userScores.get(userId);
        return (user != null) ? user.getCurrentProgress() : 0.0;
    }

    // --- PRIVATE HELPER METHODS ---

    /**
     * Ensures a UserScore object exists for a given userId. If not, creates a new one
     * and adds it to the userScores map and the leaderboard.
     * @param userId The ID of the user to initialize.
     */
    private void initializeUser(String userId) {
        if (!userScores.containsKey(userId)) {
            UserScore newUser = new UserScore(userId);
            userScores.put(userId, newUser);
            leaderboard.addOrUpdateScore(newUser); // Add to leaderboard's internal map
            System.out.println("Initialized new user: " + userId);
        }
    }

    /**
     * Loads predefined badges into the availableBadges list.
     * In a real application, these might come from a configuration file, database, or a dedicated BadgeService.
     */
    private void loadInitialBadges() {
        // Example badges related to Cyberbully awareness
        availableBadges.add(new Badge("Awareness Beginner", "Completed first learning module."));
        availableBadges.add(new Badge("Quiz Whiz", "Scored 80%+ on a quiz."));
        availableBadges.add(new Badge("Cyber Safety Advocate", "Completed all safety modules."));
        availableBadges.add(new Badge("Bully Blocker", "Achieved maximum points in a specific section."));
        availableBadges.add(new Badge("Community Champion", "Reached highest level on the leaderboard."));

        // NEW BADGES for quiz correct answers
        availableBadges.add(new Badge("Quiz Challenger", "Correctly answered 5+ questions in one quiz."));
        availableBadges.add(new Badge("Quiz Champion", "Correctly answered 10+ questions in one quiz."));
        availableBadges.add(new Badge("Quiz Grandmaster", "Correctly answered 15+ questions in one quiz."));

        System.out.println("Initial badges loaded: " + availableBadges.size());
    }

    /**
     * Checks if the user qualifies for any new badges based on their current performance (points, progress).
     * This method contains the specific logic for awarding badges.
     * @param userId The ID of the user to check.
     * @param quizCorrectAnswers The number of correct answers in the just-completed quiz.
     * @param quizTotalQuestions The total questions in the just-completed quiz.
     * @return True if any new badge was awarded, false otherwise.
     */
    private boolean checkBadgeCriteria(String userId, int quizCorrectAnswers, int quizTotalQuestions) {
        UserScore user = userScores.get(userId);
        boolean awardedNewBadge = false;

        if (user == null) {
            return false;
        }

        // --- Badges based on Overall Accumulated Points / Progress ---
        // Example: Award "Quiz Whiz" badge for 800+ total points
        if (user.getTotalPoints() >= 800 && !user.hasBadge("Quiz Whiz")) {
            awardBadge(userId, "Quiz Whiz");
            awardedNewBadge = true;
        }

        // Example: Award "Awareness Beginner" badge for reaching 20% overall progress
        if (user.getCurrentProgress() >= 20.0 && !user.hasBadge("Awareness Beginner")) {
            awardBadge(userId, "Awareness Beginner");
            awardedNewBadge = true;
        }

        // --- NEW Badges based on CURRENT QUIZ performance ---
        // Quiz Challenger: 5+ correct answers in one quiz
        if (quizCorrectAnswers >= 5 && !user.hasBadge("Quiz Challenger")) {
            awardBadge(userId, "Quiz Challenger");
            awardedNewBadge = true;
        }

        // Quiz Champion: 10+ correct answers in one quiz
        if (quizCorrectAnswers >= 10 && !user.hasBadge("Quiz Champion")) {
            awardBadge(userId, "Quiz Champion");
            awardedNewBadge = true;
        }

        // Quiz Grandmaster: 15+ correct answers in one quiz
        if (quizCorrectAnswers >= 15 && !user.hasBadge("Quiz Grandmaster")) {
            awardBadge(userId, "Quiz Grandmaster");
            awardedNewBadge = true;
        }

        // Add more complex logic for other badges based on your game design
        return awardedNewBadge;
    }
}