// Scorable.java
// Implement by CASEY ERVIN ANAK CLIFTON 98409
// Implement by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
public interface Scorable {
    int getScore();
    double getScorePercentage();
    String getFeedbackMessage(double scorePercentage);
    void reset();
}