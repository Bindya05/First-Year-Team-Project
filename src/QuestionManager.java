package src;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*;
import org.junit.jupiter.api.Test;


/**
 * This class manages a collection of questions, allowing addition, modification, and removal of questions.
 * It also provides functionality to list all questions and save/load them to/from a file.
 */
public class QuestionManager {
    private static List<Question> questions;
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Retrieves the list of questions.
     * @return The list of questions.
     */
    public List<Question> getQuestions() {
        return questions;
    }

    /**
     * Constructs a QuestionManager object with an empty list of questions.
     */
    public QuestionManager() {
        questions = new ArrayList<>();

    }
    //  load question from file

    public static void loadQuestionsFromFile() {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("questions.dat"))) {
            questions = (List<Question>) inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {

        }
    }

    //  save question to file
    @Test
    public void saveQuestionsToFile() {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("questions.dat"))) {
            outputStream.writeObject(questions);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //  add question
    public void addQuestion() {
        System.out.print("Enter question text: ");
        String questionText = scanner.nextLine();
        System.out.println("Choose question type:");
        System.out.println("1. Single Choice");
        System.out.println("2. Multiple Choice");
        System.out.println("3. Free Response");
        System.out.print("Enter your choice: ");
        int questionType = scanner.nextInt();
        scanner.nextLine(); // consume newline

        List<String> options = new ArrayList<>();
        List<String> correctAnswers = new ArrayList<>();

        switch (questionType) {
            case 1:
                // Single choice question
                System.out.print("Enter number of options: ");
                int numOptions = scanner.nextInt();
                scanner.nextLine(); // consume newline

                for (int i = 0; i < numOptions; i++) {
                    System.out.print("Enter option " + (i + 1) + ": ");
                    options.add(scanner.nextLine());
                }

                System.out.print("Enter correct answer: ");
                correctAnswers.add(scanner.nextLine());
                break;
            case 2:
                // Multiple choice question
                System.out.print("Enter number of options: ");
                int numOptionsMultiple = scanner.nextInt();
                scanner.nextLine(); // consume newline

                for (int i = 0; i < numOptionsMultiple; i++) {
                    System.out.print("Enter option " + (i + 1) + ": ");
                    options.add(scanner.nextLine());
                }

                System.out.print("Enter number of correct answers: ");
                int numCorrectAnswers = scanner.nextInt();
                scanner.nextLine(); // consume newline

                for (int i = 0; i < numCorrectAnswers; i++) {
                    System.out.print("Enter correct answer " + (i + 1) + ": ");
                    correctAnswers.add(scanner.nextLine());
                }
                break;
            case 3:
                // Free response question
                System.out.print("Enter correct answer: ");
                correctAnswers.add(scanner.nextLine());
                break;
            default:
                System.out.println("Invalid question type. Question not added.");
                return;
        }

        Question newQuestion = new Question(questionText, options, correctAnswers);
        questions.add(newQuestion);
        System.out.println("Question added successfully.");
    }
    //  modify question
    @Test
    public void modifyQuestion() {
        if (questions.isEmpty()) {
            System.out.println("No questions available to modify.");
            return;
        }

        System.out.print("Enter question number to modify (1-" + questions.size() + "): ");
        int index = scanner.nextInt();
        scanner.nextLine(); // consume newline
        if (index < 1 || index > questions.size()) {
            System.out.println("Invalid question number.");
            return;
        }

        Question currentQuestion = questions.get(index - 1);

        System.out.print("Enter new question text (or press Enter to keep the same): ");
        String newQuestionText = scanner.nextLine();
        if (!newQuestionText.isEmpty()) {
            currentQuestion.setQuestionText(newQuestionText);
        }

        List<String> options = currentQuestion.getOptions();
        for (int i = 0; i < options.size(); i++) {
            System.out.print("Enter new option " + (i + 1) + " (or press Enter to keep the same): ");
            String newOption = scanner.nextLine();
            if (!newOption.isEmpty()) {
                currentQuestion.modifyOption(i, newOption);
            }
        }

        List<String> correctAnswers = currentQuestion.getCorrectAnswers();
        for (int i = 0; i < correctAnswers.size(); i++) {
            System.out.print("Enter new correct answer " + (i + 1) + " (or press Enter to keep the same): ");
            String newAnswer = scanner.nextLine();
            if (!newAnswer.isEmpty()) {
                correctAnswers.set(i, newAnswer);
            }
        }

        System.out.println("Question modified successfully.");
    }

    //  remove question
    @Test
    public void removeQuestion() {
        if (questions.isEmpty()) {
            System.out.println("No questions available to remove.");
            return;
        }

        System.out.print("Enter question number to remove (1-" + questions.size() + "): ");
        int index = scanner.nextInt();
        scanner.nextLine(); // consume newline
        if (index < 1 || index > questions.size()) {
            System.out.println("Invalid question number.");
            return;
        }

        questions.remove(index - 1);
        System.out.println("Question removed successfully.");
    }

    //  list all questions
    @Test
    public void listQuestions() {
        if (questions.isEmpty()) {
            System.out.println("No questions available.");
            return;
        }

        for (int i = 0; i < questions.size(); i++) {
            System.out.println("Question " + (i + 1) + ": " + questions.get(i).getQuestionText());
        }
    }

    /**
     * The main method to run the Question Manager program.
     * @param args Command-line arguments (not used).
     */


    public static void main(String[] args) {
        QuestionManager questionManager = new QuestionManager();

        questionManager.loadQuestionsFromFile();

        while (true) {
            System.out.println("1. Add Question");
            System.out.println("2. Modify Question");
            System.out.println("3. Remove Question");
            System.out.println("4. List Questions");
            System.out.println("5. Sava questions");
            System.out.println("6. Generate Paper Quiz");
            System.out.println("7. Run Quiz");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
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
                    break;
                case 6:
                    PenAndPaperGenerator.GeneratePaperQuiz(questionManager);
                    break;
                case 7:
                    // Create an instance of QuestionManager first
                    QuestionManager qm = new QuestionManager();
                    // Then load questions into this instance
                    qm.loadQuestionsFromFile();
                    // Create an instance of Summary
                    Summary summary = new Summary();
                    // Pass the Summary instance and the QuestionManager instance with loaded questions to Quiz
                    Quiz quiz = new Quiz(qm, summary);
                    // Run the quiz
                    quiz.RunQuiz();

                    break;

                case 8:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 7.");
            }
        }
    }
}