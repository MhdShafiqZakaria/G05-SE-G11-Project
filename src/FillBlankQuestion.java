/**
 * FillBlankQuestion.java
 * A fill-in-the-blank question: user types the missing word exactly. */
// Implement by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
public class FillBlankQuestion extends AbstractQuestion
 {
    public FillBlankQuestion(String prompt, String correctAnswer)
    {
        // Append “___” to denote blank
        super(prompt + " ___", correctAnswer);
    }

    @Override
    public void displayQuestion()
    {
        System.out.println("[Fill] " + prompt);
    }

    @Override
    public boolean checkAnswer(String answer) 
    {
        // Case-insensitive exact match
        return answer != null && answer.equalsIgnoreCase(correctAnswer);
    }
}
