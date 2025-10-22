// Implement by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
/**
 * DefaultFeedbackStrategy.java
 * Implements the standard feedback scale:
 * 80–100: Outstanding!  
 * 60–79: That’s good!  
 * 40–59: Good try!  
 * 20–39: You can do better!  
 *  0–19: Don’t give up!*/
public class DefaultFeedbackStrategy implements FeedbackStrategy
 {
    @Override
    public String getMessage(double pct)
    {
        if (pct >= 80) return "Outstanding!";
        if (pct >= 60) return "That's good!";
        if (pct >= 40) return "Good try!";
        if (pct >= 20) return "You can do better!";
        return "Don't give up!";
    }
}
