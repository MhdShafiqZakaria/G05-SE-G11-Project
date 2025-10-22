// UserDataManager.java
// Implement by CASEY ERVIN ANAK CLIFTON 98409
// Implement by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import java.io.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserDataManager {

    private Map<String, UserScore> users;
    private static final String DATA_FILE = "users.dat";

    public UserDataManager() {
        users = new HashMap<>();
        loadUserData();
    }

    public void saveUserData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(users);
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadUserData() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
                Object obj = ois.readObject();
                if (obj instanceof Map) {
                    users = (Map<String, UserScore>) obj;
                } else {
                    System.err.println("Data file corrupted. Starting with empty data.");
                    users = new HashMap<>();
                }
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading user data: " + e.getMessage());
                users = new HashMap<>();
            }
        }
    }

    public UserScore getUserScoreProfile(String userId) {
        return users.computeIfAbsent(userId, UserScore::new);
    }

    public List<UserScore> getAllUserScoreProfiles() {
        return new java.util.ArrayList<>(users.values());
    }

    public void updateUserData(String userId, int pointsToAdd, double quizProgressPercentage, int correctAnswersInQuiz, int totalQuestionsInQuiz) {
        UserScore userProfile = getUserScoreProfile(userId);
        userProfile.addPoints(pointsToAdd);

        if (quizProgressPercentage >= 0.0 && quizProgressPercentage <= 100.0) {
            userProfile.setProgress(quizProgressPercentage);
        }

        checkAndAwardBadges(userProfile, correctAnswersInQuiz, totalQuestionsInQuiz);
        saveUserData();
    }

    public int getUserPoints(String userId) {
        UserScore userProfile = users.get(userId);
        return (userProfile != null) ? userProfile.getTotalPoints() : 0;
    }

    public List<Badge> getUserBadges(String userId) {
        UserScore userProfile = users.get(userId);
        return (userProfile != null) ? userProfile.getEarnedBadges() : Collections.emptyList();
    }

    public List<UserScore> getLeaderboard() {
        List<UserScore> leaderboard = new java.util.ArrayList<>(users.values());
        Collections.sort(leaderboard);
        return leaderboard;
    }

    private void checkAndAwardBadges(UserScore userProfile, int correctAnswers, int totalQuestions) {
        if (userProfile.getTotalPoints() >= 500 && !userProfile.hasBadge("Point Pro")) {
            userProfile.addBadge(new Badge("Point Pro", "Earned 500 total points across all quizzes!"));
        }

        if (totalQuestions > 0 && correctAnswers == totalQuestions && !userProfile.hasBadge("Perfect Quizzer")) {
             userProfile.addBadge(new Badge("Perfect Quizzer", "Completed a quiz with 100% accuracy!"));
        }
    }
}