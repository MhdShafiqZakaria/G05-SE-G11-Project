/**
 * ShortAnswerQuestion.java
 * Expects a short text response containing all given keywords (in any order).*/
// Implement by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import java.util.List;

public class ShortAnswerQuestion extends AbstractQuestion 
{
    /** Keywords that must appear in answer text. */
    private final List<String> keywords;

    /**@param prompt   question text @param keywords list of required keywords*/
    public ShortAnswerQuestion(String prompt, List<String> keywords) 
    {
        super(prompt, null);  // correctAnswer unused
        this.keywords = keywords;
    }

    @Override
    public void displayQuestion() 
    {
        System.out.println("[Short] " + prompt);
    }

    @Override
    public boolean checkAnswer(String answer) 
    {
        if (answer == null) return false;
        String lower = answer.toLowerCase();
        // ensure all keywords are present
        return keywords.stream().allMatch(k -> lower.contains(k.toLowerCase()));
    }
}
