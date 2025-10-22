// Leaderboard.java
// This class manages the collection of user scores specifically for the leaderboard,
// including sorting and handling data storage (to/from a text file).
// Implement by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Leaderboard
{
    // Using a map for quick access and update of user scores by userId
    private Map<String, UserScore> scores;

    /**
     * Constructor for Leaderboard.
     * Initializes the scores map.
     */
    public Leaderboard() {
        this.scores = new HashMap<>();
    }

    /**
     * Adds a new UserScore or updates an existing one in the leaderboard.
     * @param userScore The UserScore object to add or update.
     */
    public void addOrUpdateScore(UserScore userScore)
    {
        if (userScore != null && userScore.getUserId() != null && !userScore.getUserId().isEmpty()) {
            scores.put(userScore.getUserId(), userScore);
            System.out.println("Leaderboard: Added or updated score for user: " + userScore.getUserId());
        } else {
            System.err.println("Leaderboard: Attempted to add/update null or invalid userScore.");
        }
    }

    /**
     * Returns a sorted list of UserScore objects for display on the leaderboard.
     * Scores are sorted in descending order based on total points.
     * @return A List of UserScore objects, sorted by points.
     */
    public List<UserScore> getSortedScores()
    {
        // Convert map values to a list, then sort them
        List<UserScore> sortedList = new ArrayList<>(scores.values());
        // Sort by total points in descending order. UserScore implements Comparable, so this is natural sort.
        // Or you can use Comparator.comparingInt(UserScore::getTotalPoints).reversed() if you prefer.
        Collections.sort(sortedList); // Uses UserScore's compareTo method
        return sortedList;
    }

    /**
     * Saves all current user scores to a specified text file.
     * Each line in the file will represent a UserScore, including points, progress, and earned badges.
     * Format: userId,totalPoints,currentProgress,badge1Name;badge2Name;...
     * @param fileName The name of the file to save the scores to.
     */
    public void saveScoresToFile(String fileName)
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName)))
        {
            for (UserScore userScore : scores.values())
             {
                StringBuilder line = new StringBuilder();
                line.append(userScore.getUserId()).append(",");
                line.append(userScore.getTotalPoints()).append(",");
                line.append(userScore.getCurrentProgress()).append(","); // Using getCurrentProgress

                // Append earned badges
                String badgesString = userScore.getEarnedBadges().stream() // Using getEarnedBadges
                                                .map(Badge::getName)
                                                .collect(Collectors.joining(";"));
                line.append(badgesString);

                writer.write(line.toString());
                writer.newLine();
            }
            System.out.println("Leaderboard: Scores successfully saved to " + fileName);
        } catch (IOException e)
        {
            System.err.println("Leaderboard: Error saving scores to file " + fileName + ": " + e.getMessage());
        }
    }

    /**
     * Loads user scores from a specified text file into the leaderboard.
     * Assumes the format: userId,totalPoints,currentProgress,badge1Name;badge2Name;...
     * Badges loaded here will be based on their names, assuming they match available badges in GamificationManager.
     * @param fileName The name of the file to load scores from.
     */
    public void loadScoresFromFile(String fileName)
    {
        scores.clear(); // Clear current scores before loading
        System.out.println("Leaderboard: Attempting to load scores from " + fileName);
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName)))
        {
            String line;
            while ((line = reader.readLine()) != null)
            {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String userId = parts[0];
                    int totalPoints = Integer.parseInt(parts[1]);
                    double currentProgress = Double.parseDouble(parts[2]);

                    UserScore userScore = new UserScore(userId);
                    userScore.addPoints(totalPoints); // Adds points cumulatively
                    userScore.setProgress(currentProgress); // Using setProgress

                    if (parts.length > 3 && !parts[3].isEmpty())
                    {
                        String[] badgeNames = parts[3].split(";");
                        for (String badgeName : badgeNames)
                        {
                            // Corrected: Badge constructor now only takes 2 arguments
                            userScore.addBadge(new Badge(badgeName, "")); // Description will be empty
                        }
                    }
                    addOrUpdateScore(userScore); // Add to internal map
                }
            }
            System.out.println("Leaderboard: Scores successfully loaded from " + fileName);
        } catch (FileNotFoundException e)
        {
            System.out.println("Leaderboard: File not found: " + fileName + ". Starting with empty leaderboard.");
        } catch (IOException | NumberFormatException e)
        {
            System.err.println("Leaderboard: Error loading scores from file " + fileName + ": " + e.getMessage());
        }
    }
}