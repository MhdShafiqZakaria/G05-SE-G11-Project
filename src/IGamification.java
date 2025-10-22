// IGamification.java
// This interface defines the contract for the gamification system.
// It specifies the core operations that any class implementing this interface must provide.
// Implement by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
public interface IGamification {

    /**
     * Updates a user's total points in the gamification system.
     * This method is typically called when a user earns points, e.g., by answering quiz questions.
     *
     * @param userId The unique identifier for the user whose points are to be updated.
     * @param points The number of points to add or subtract from the user's total.
     */
    void updatePoints(String userId, int points);

    /**
     * Awards a specific badge to a user.
     * This method is called when a user meets the criteria for a particular badge.
     *
     * @param userId The unique identifier for the user to whom the badge is to be awarded.
     * @param badgeName The name of the badge to be awarded.
     */
    void awardBadge(String userId, String badgeName);

    /**
     * Updates a user's overall progress in the application, and also processes quiz-specific performance
     * for potential badge awards.
     *
     * @param userId The unique identifier for the user whose progress is to be updated.
     * @param overallProgress A double value representing the user's overall progress (e.g., between 0.0 and 100).
     * @param quizCorrectAnswers The number of questions the user got correct in the *most recently completed quiz*.
     * @param quizTotalQuestions The total number of questions in the *most recently completed quiz*.
     */
    void updateProgress(String userId, double overallProgress, int quizCorrectAnswers, int quizTotalQuestions);

    /**
     * Retrieves the current leaderboard data, typically a sorted list of users by their scores.
     *
     * @return A List of UserScore objects, representing the current leaderboard ranking.
     */
    java.util.List<UserScore> getLeaderboard();
}