import quiz_system.Multi_user;
import quiz_system.PenAndPaperGenerator;
import quiz_system.QuestionManager;
import quiz_system.Quiz;

/**
 * This class represents a test session where questions are presented to the user and scored.
 */
public class Test {
    private QuestionManager questionManager;


    /**
     * Constructs a Test object.
     * Initializes the QuestionManager and Scanner, and loads questions from file.
     */
    public Test() {
        questionManager = new QuestionManager();
    }

    /**
     * Starts the test session.
     * Presents questions to the user, collects answers, and computes the score.
     */
    public void startTest() {
        // To add student information input before the start of the exam.
        System.out.println("Please enter your information before starting the test.");
        Multi_user user = Multi_user.getInstance();

        System.out.println("Welcome to the Test!");
        Quiz q = new Quiz(questionManager.getQuestions());
        q.RunQuiz(user);
        // Matthew: Adding my own test code for the Paper quiz generation here ;P
        PenAndPaperGenerator.GeneratePaperQuiz(questionManager);
    }

    /**
     * The main method to start the test.
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        Test test = new Test();
        test.startTest();
    }
}
