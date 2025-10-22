/*
 * QuizManager.java
 * Manages quiz flow: loading questions, tracking score, applying feedback.
 */
// Implement by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import java.util.*;
public class QuizManager 
{
    private final List<Question> questions = new ArrayList<>();
    private final FeedbackStrategy feedbackStrategy;
    private int correctCount = 0;

    public QuizManager(FeedbackStrategy feedbackStrategy) 
    {
        this.feedbackStrategy = feedbackStrategy;
        loadQuestions();
    }

private void loadQuestions() 
{
    // 1-6: Multiple‑Choice
    questions.add(new MCQQuestion(
        "What is cyberbullying?",
        new String[]{ "Harassment online", "Video game", "Bug", "Email service" },
        "Harassment online"
    ));
    questions.add(new MCQQuestion(
        "Which social media platform was one of the first linked to cyberbullying cases?",
        new String[]{ "MySpace", "LinkedIn", "Facebook", "Reddit" },
        "MySpace"
    ));
    questions.add(new MCQQuestion(
        "Cyberbullying typically happens via which medium?",
        new String[]{ "Text messages", "In-person meetings", "Radio", "Television" },
        "Text messages"
    ));
    questions.add(new MCQQuestion(
        "What legal term describes repeated online harassment?",
        new String[]{ "Cyberstalking", "Cybersurfing", "Cyberharvesting", "Cybermining" },
        "Cyberstalking"
    ));
    questions.add(new MCQQuestion(
        "Which age group is most at risk for cyberbullying?",
        new String[]{ "Teenagers", "Senior citizens", "Infants", "Corporate executives" },
        "Teenagers"
    ));
    questions.add(new MCQQuestion(
        "A common psychological effect of cyberbullying is:",
        new String[]{ "Anxiety and depression", "Increased appetite", "Enhanced coding skills", "Better sleep" },
        "Anxiety and depression"
    ));

    // 7-12: True/False
    questions.add(new TrueFalseQuestion(
        "Cyberbullying only happens between strangers.", false
    ));
    questions.add(new TrueFalseQuestion(
        "Posting embarrassing photos without consent is a form of cyberbullying.", true
    ));
    questions.add(new TrueFalseQuestion(
        "Deleting harmful remarks immediately stops cyberbullying.", false
    ));
    questions.add(new TrueFalseQuestion(
        "Cyberbullying can occur via email.", true
    ));
    questions.add(new TrueFalseQuestion(
        "Legal consequences for cyberbullying are the same worldwide.", false
    ));
    questions.add(new TrueFalseQuestion(
        "Victims of cyberbullying can experience decreased school performance.", true
    ));

    // 13-16: Fill in the Blank
    questions.add(new FillBlankQuestion(
        "Sending threatening or harassing messages online is called", "cyberstalking"
    ));
    questions.add(new FillBlankQuestion(
        "Creating a fake profile to embarrass someone is called", "impersonation"
    ));
    questions.add(new FillBlankQuestion(
        "Repeated harassment toward a person via digital channels is called", "cyberbullying"
    ));
    questions.add(new FillBlankQuestion(
        "Excluding someone from an online group on purpose is called social", "ostracism"
    ));

    // 17-20: Short Answer (keywords must match)
    questions.add(new ShortAnswerQuestion(
        "Name two emotional impacts cyberbullying can have on victims.",
        Arrays.asList("anxiety", "depression")
    ));
    questions.add(new ShortAnswerQuestion(
        "List one way schools can help prevent cyberbullying.",
        Arrays.asList("education", "policies")
    ));
    questions.add(new ShortAnswerQuestion(
        "What is one legal step a victim can take against cyberbullying?",
        Arrays.asList("report", "law enforcement")
    ));
    questions.add(new ShortAnswerQuestion(
        "Mention one online safety practice to reduce cyberbullying risks.",
        Arrays.asList("privacy settings", "password protection")
    ));
}

    public void startQuiz() 
    {
        Scanner scanner = new Scanner(System.in);
        for (Question q : questions) {
            q.displayQuestion();
            System.out.print("Your answer: ");
            String ans = scanner.nextLine();
            try 
            {
                if (q.checkAnswer(ans)) 
                {
                    correctCount++;
                    System.out.println("Correct!\n");
                } else 
                {
                    System.out.println("Incorrect.\n");
                }
            } catch (InvalidAnswerException e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }
        displayFinalScore();
    }

    private void displayFinalScore() 
    {
        int total = questions.size();
        double pct = correctCount * 100.0 / total;
        System.out.printf("You scored %d/%d (%.1f%%)%n", correctCount, total, pct);
        System.out.println(feedbackStrategy.getMessage(pct));
    }
        // Added getter methods for UI integration
    public Question getQuestion(int index) 
    {
        return questions.get(index);
    }
    public String getQuestionPrompt(int index) 
    {
        return questions.get(index) instanceof AbstractQuestion
            ? ((AbstractQuestion) questions.get(index)).prompt
            : "";
    }
    public int getTotalQuestions() 
    {
        return questions.size();
    }
    public int getCorrectCount() 
    {
        return correctCount;
    }
    public void incrementCorrectCount() 
    {
        correctCount++;
    }
    public String getFeedbackMessage(double percentage) 
    {
        return feedbackStrategy.getMessage(percentage);
    }
}