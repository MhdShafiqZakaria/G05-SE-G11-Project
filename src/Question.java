/**Question.java
 * Defines the contract for all question types in the cyberbullying quiz.
 * @author NORMAN YUSOFF BIN SHAMSUL FANSURY 97640*/
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
public interface Question 
{
    /*Displays the question prompt (and options, if any) to the user. */
    void displayQuestion();

    /** Checks whether the provided answer is correct.@param answer the user's answer (text, letter, or boolean string) @return true if the answer matches the correct answer 
     * @throws InvalidAnswerException if the format or value is not acceptable */
    boolean checkAnswer(String answer) throws InvalidAnswerException;

    /* Returns a short string identifying the question type* (e.g. "MCQQuestion", "TrueFalseQuestion"). */
    String getQuestionType();
}
