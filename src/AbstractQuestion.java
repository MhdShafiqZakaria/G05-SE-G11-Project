/**
 * AbstractQuestion.java
 * Base class for all questions: holds prompt and correctAnswer fields,* enforces non-null prompt, and delegates display/check to subclasses.*/
 // Implement by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
public abstract class AbstractQuestion implements Question
 {
    /** The text of the question prompt. */
    protected final String prompt;

    /** The canonical correct answer (string). */
    protected final String correctAnswer;

    /** @param prompt the question text (must be non-null, non-empty) @param correctAnswer the correct answer string @throws IllegalArgumentException if prompt is empty */
    public AbstractQuestion(String prompt, String correctAnswer)
    {
        if (prompt == null || prompt.isEmpty())
        {
            throw new IllegalArgumentException("Prompt cannot be empty");
        }
        this.prompt = prompt;
        this.correctAnswer = correctAnswer;
    }

    @Override public abstract void displayQuestion();
    @Override public abstract boolean checkAnswer(String answer) throws InvalidAnswerException;

    @Override
    public String getQuestionType()
    {
        // returns class name, e.g. "MCQQuestion"
        return getClass().getSimpleName();
    }
}
