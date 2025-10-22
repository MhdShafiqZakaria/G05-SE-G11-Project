// UserScore.java
// Implement CASEY ERVIN ANAK CLIFTON 98409
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserScore implements Serializable, Comparable<UserScore>
{
    private static final long serialVersionUID = 1L;

    private String userId;
    private int totalPoints;
    private Map<String, Badge> badges;
    private double overallProgress;

    public UserScore(String userId)
    {
        this.userId = userId;
        this.totalPoints = 0;
        this.badges = new HashMap<>();
        this.overallProgress = 0.0;
    }

    public String getUserId() {
        return userId;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    // Renamed to match GamificationManager's usage
    public List<Badge> getEarnedBadges() {
        return new ArrayList<>(badges.values());
    }

    // Renamed to match GamificationManager's usage
    public double getCurrentProgress() {
        return overallProgress;
    }

    public void addPoints(int points)
    {
        if (points > 0) {
            this.totalPoints += points;
        }
    }

    public void addBadge(Badge badge)
    {
        if (badge != null && badge.getName() != null)
        {
            this.badges.put(badge.getName(), badge);
        }
    }

    // Renamed to match GamificationManager's usage
    public void setProgress(double progress) {
        this.overallProgress = Math.max(0.0, Math.min(100.0, progress));
    }

    public boolean hasBadge(String badgeName) {
        return badges.containsKey(badgeName);
    }

    @Override
    public int compareTo(UserScore other)
    {
        // Sort in descending order of total points
        return Integer.compare(other.totalPoints, this.totalPoints);
    }
}