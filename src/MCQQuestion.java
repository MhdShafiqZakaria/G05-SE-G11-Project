/**
 * MCQQuestion.java
 * Concrete class for multiple‐choice questions. Displays a list of options labeled A, B, C, … and checks single‐letter answers.*/
// Implement by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import java.util.Arrays;
import java.util.List;

public class MCQQuestion extends AbstractQuestion 
{
    /** The ordered list of answer options. */
    private final List<String> options;

    /** @param prompt question text @param options non-empty list of options @param correctAnswer exact correct option text (case-insensitive)*/
    public MCQQuestion(String prompt, List<String> options, String correctAnswer) 
    {
        super(prompt, correctAnswer);
        if (options == null || options.isEmpty()) 
        {
            throw new IllegalArgumentException("Options list cannot be null or empty");
        }
        this.options = options;
    }

    /** Convenience ctor from String[].*/
    public MCQQuestion(String prompt, String[] opts, String correctAnswer) 
    {
        this(prompt, Arrays.asList(opts), correctAnswer);
    }

    /** Exposes the options for UI rendering. */
    public List<String> getOptions() 
    {
        return options;
    }

    @Override
    public void displayQuestion() 
    {
        System.out.println("[MCQ] " + prompt);
        char label = 'A';
        for (String opt : options) {
            System.out.printf("  %c) %s%n", label++, opt);
        }
    }

    @Override
    public boolean checkAnswer(String answer) throws InvalidAnswerException 
    {
        // Validate format: single letter
        if (answer == null || answer.length() != 1) {
            throw new InvalidAnswerException("Use a single letter (A, B, C, ...)");
        }
        int idx = Character.toUpperCase(answer.charAt(0)) - 'A';
        if (idx < 0 || idx >= options.size()) {
            throw new InvalidAnswerException("Option out of range");
        }
        return options.get(idx).equalsIgnoreCase(correctAnswer);
    }
}
