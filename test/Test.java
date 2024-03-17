package test;
import src.Multi_user;
import src.QuestionManager;
import src.PenAndPaperGenerator;
import src.Quiz;
import src.Summary;
/**
 * This class represents a test session where questions are presented to the user and scored.
 */
public class Test {
    private QuestionManager questionManager;
    private Summary summary;

    /**
     * Constructs a Test object.
     * Initializes the QuestionManager and Scanner, and loads questions from file.
     */
    public Test() {
        questionManager = new src.QuestionManager();
        summary = new src.Summary();
    }

    /**
     * Starts the test session.
     * Presents questions to the user, collects answers, and computes the score.
     */
    public void startTest() {

        System.out.println("Please enter your information before starting the test.");
        Multi_user user = Multi_user.getInstance();

        System.out.println("Welcome to the Test!");
        Quiz q = new Quiz(questionManager, summary);
        q.RunQuiz();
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
