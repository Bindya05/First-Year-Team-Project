package src.quiz_system;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

import static src.quiz_system.QuestionManager.questions;

/**
 * This is class to implement all the features of the class in the src.quiz_system
 */

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static QuestionManager questionManager = new QuestionManager();
    static Summary summary = new Summary();
    public static void main(String[] args) {

        questionManager.loadQuestionsFromFile();

        while (true) {
            System.out.println("\nMenu");
            System.out.println("  1. Add Question");
            System.out.println("  2. Modify Question");
            System.out.println("  3. Remove Question");
            System.out.println("  4. List Questions");
            System.out.println("  5. Exit and save questions");
            System.out.println("  6. Generate Paper Quiz");
            System.out.println("  7. Run Quiz");
            System.out.println("  8. Run Revision Quiz");
            System.out.println("  9. Show log of the quizzes");
            System.out.print("Enter your choice: ");
            int choice = 0;
            try{
                choice = scanner.nextInt();

            }
            catch(InputMismatchException e){
                System.out.println("The input was not an integer.");
            }
            catch(NoSuchElementException e){
                System.out.println("There was no such element");
            }
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println();
                    questionManager.addQuestion();
                    break;
                case 2:
                    questionManager.modifyQuestion();
                    break;
                case 3:
                    questionManager.removeQuestion();
                    break;
                case 4:
                    questionManager.listQuestions();
                    break;
                case 5:
                    questionManager.saveQuestionsToFile();
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                case 6:
                    PenAndPaperGenerator.GeneratePaperQuiz(questionManager);
                    break;
                case 7:
                    Quiz quiz = new Quiz(questionManager, summary);
                    Multi_user user = Multi_user.getInstance();
                    quiz.RunQuiz(user);
                    break;
                case 8:
                    Revision revision = new Revision(questions);
                    revision.startRevision();
                    break;
                case 9:
                    Report.showLog(scanner);
                    //System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 8.");
            }
        }
    }
}



