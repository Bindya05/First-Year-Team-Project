import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import src.Question;
import src.QuestionManager;
import src.PenAndPaperGenerator;
import src.Quiz;

/**
 * This class represents a test session where questions are presented to the user and scored.
 */
public class Test {
    private QuestionManager questionManager;
    private Scanner scanner;

    /**
     * Constructs a Test object.
     * Initializes the QuestionManager and Scanner, and loads questions from file.
     */
    public Test() {
        questionManager = new src.QuestionManager();
        scanner = new Scanner(System.in);
        questionManager.loadQuestionsFromFile();
    }

    /**
     * Starts the test session.
     * Presents questions to the user, collects answers, and computes the score.
     */
    public void startTest() {
        System.out.println("Welcome to the Test!");


        //Matthew: Adding my own test code for the Paper quiz generation here ;P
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
