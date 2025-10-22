/**
 * FeedbackStrategy.java
 * Strategy interface for end‐of‐quiz feedback messages.*/
// Implement by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
public interface FeedbackStrategy
{
    /**@param percentage the user’s score percentage (0–100) @return a motivational message*/
    String getMessage(double percentage);
}
