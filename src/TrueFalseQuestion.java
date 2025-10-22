/**
 * TrueFalseQuestion.java
 * Represents a true/false question, accepting "true" or "false" answers.*/
 // Implement by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
 // Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
public class TrueFalseQuestion extends AbstractQuestion 
{
    /** @param prompt  question text @param correct the boolean correct answer */
    public TrueFalseQuestion(String prompt, boolean correct) 
    {
        super(prompt, Boolean.toString(correct));
    }

    @Override
    public void displayQuestion() 
    {
        System.out.println("[True/False] " + prompt + " (true/false)");
    }

    @Override
    public boolean checkAnswer(String answer) throws InvalidAnswerException 
    {
        if (!"true".equalsIgnoreCase(answer) && !"false".equalsIgnoreCase(answer)) 
        {
            throw new InvalidAnswerException("Answer must be 'true' or 'false'");
        }
        return answer.equalsIgnoreCase(correctAnswer);
    }
}
