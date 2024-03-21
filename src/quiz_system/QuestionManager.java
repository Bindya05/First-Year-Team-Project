package src.quiz_system;

import java.io.*;
import java.util.*;


/**
 * This class manages a collection of questions, allowing addition, modification, and removal of questions.
 * It also provides functionality to list all questions and save/load them to/from a file.
 */
public class QuestionManager {
    static List<Question> questions;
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
    /**
     * This is the method to load all the questions that have been saved to questions.dat file so they can be used
     * for the quiz and revision quiz
     */
    public static void loadQuestionsFromFile() {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("questions.dat"))) {
            questions = (List<Question>) inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {

        }
    }

    /**
     * This method is used to save all new questions being added to the questions.dat file so they cane be used later
     * when the program is run again
     */
    void saveQuestionsToFile() {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("questions.dat"))) {
            outputStream.writeObject(questions);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * This method is used to add new questions that can be saved to the questions.dat file later on using the options
     * in the CLI which is given to the user at the start of the program. It asks the user for the question text,
     * whether it is single choice, multiple choice or free response and the answers to the questions.
     */
    public void addQuestion() {
        System.out.print("Please enter the question: ");
        String questionText = scanner.nextLine();
        System.out.println("Choose question type:");
        System.out.println("1. Single Choice");
        System.out.println("2. Multiple Choice");
        System.out.println("3. Free Response");
        System.out.print("Enter your choice: ");
        int questionType = 0;
        try{
            questionType = scanner.nextInt();
        }
        catch(InputMismatchException e){
            System.out.println("The input was not an integer. Returning to main menu...");
            scanner.nextLine(); //consume newline
            return;
        }
        scanner.nextLine(); // consume newline

        List<String> options = new ArrayList<>();
        List<String> correctAnswers = new ArrayList<>();

        switch (questionType) {
            case 1:
                // Single choice question
                System.out.print("Please enter the number of options: ");
                int numOptions = 0;
                try{
                    numOptions = scanner.nextInt();
                }
                catch(InputMismatchException e){
                    System.out.println("The input was not an integer. Returning to main menu...");
                    scanner.nextLine(); //consume newline
                    return;
                }
                scanner.nextLine(); // consume newline

                for (int i = 0; i < numOptions; i++) {
                    System.out.print("Enter the option " + (i + 1) + ": ");
                    options.add(scanner.nextLine());
                }

                System.out.print("Enter the correct answer(content): ");
                String ans;
                ans = scanner.nextLine();
                correctAnswers.add(ans.toLowerCase().trim());
                break;
            case 2:
                // Multiple choice question
                System.out.print("Please enter the number of options: ");
                int numOptionsMultiple = 0;
                try{
                    numOptionsMultiple = scanner.nextInt();
                }
                catch(InputMismatchException e){
                    System.out.println("The input was not an integer. Returning to main menu...");
                    scanner.nextLine(); //consume newline
                    return;
                }
                scanner.nextLine(); // consume newline

                for (int i = 0; i < numOptionsMultiple; i++) {
                    System.out.print("Enter the option " + (i + 1) + ": ");
                    options.add(scanner.nextLine());
                }

                System.out.print("Please enter the number of correct answers: ");
                int numCorrectAnswers = 0;
                try{
                    numCorrectAnswers = scanner.nextInt();
                }
                catch(InputMismatchException e){
                    System.out.println("The input was not an integer. Returning to main menu...");
                    scanner.nextLine(); //consume newline
                    return;
                }
                scanner.nextLine(); // consume newline

                for (int i = 0; i < numCorrectAnswers; i++) {
                    System.out.print("Enter the correct answer " + (i + 1) + "(content): ");
                    correctAnswers.add(scanner.nextLine().toLowerCase().trim());
                }
                break;
            case 3:
                // Free response question
                System.out.print("Enter the correct answer: ");
                correctAnswers.add(scanner.nextLine().toLowerCase().trim());
                break;
            default:
                System.out.println("Invalid question type. Question not added.");
                return;
        }

        Question newQuestion = new Question(questionText, options, correctAnswers);
        questions.add(newQuestion);
        System.out.println("Question added successfully.");
    }

    /**
     * This method allows the user to edit questions taken from the questions.dat file.
     */
    public void modifyQuestion() {
        if (questions.isEmpty()) {
            System.out.println("No questions available to modify.");
            return;
        }

        System.out.print("Enter the question number to modify (1-" + questions.size() + "): ");
        int index = 0;
        try{
            index = scanner.nextInt();
        }
        catch(InputMismatchException e){
            System.out.println("The input was not an integer. Returning to main menu...");
            scanner.nextLine(); //consume newline
            return;
        }
        scanner.nextLine(); // consume newline
        if (index < 1 || index > questions.size()) {
            System.out.println("Invalid question number.");
            return;
        }

        Question currentQuestion = questions.get(index - 1);

        System.out.print("Enter the new question text (or press Enter to keep the same): ");
        String newQuestionText = scanner.nextLine();
        if (!newQuestionText.isEmpty()) {
            currentQuestion.setQuestionText(newQuestionText);
        }

        List<String> options = currentQuestion.getOptions();
        for (int i = 0; i < options.size(); i++) {
            System.out.print("Enter the new option " + (i + 1) + " (or press Enter to keep the same): ");
            String newOption = scanner.nextLine();
            if (!newOption.isEmpty()) {
                currentQuestion.modifyOption(i, newOption);
            }
        }

        List<String> correctAnswers = currentQuestion.getCorrectAnswers();
        for (int i = 0; i < correctAnswers.size(); i++) {
            System.out.print("Enter the new correct answer " + (i + 1) + " (or press Enter to keep the same): ");
            String newAnswer = scanner.nextLine();
            if (!newAnswer.isEmpty()) {
                correctAnswers.set(i, newAnswer.toLowerCase().trim());
            }
        }

        System.out.println("Question modified successfully.");
    }

    /**
     * This method allows the user to remove questions from questions.dat file
     */
    public void removeQuestion() {
        if (questions.isEmpty()) {
            System.out.println("No questions available to remove.");
            return;
        }

        System.out.print("Enter the question number to remove (1-" + questions.size() + "): ");
        int index = 0;
        try{
            index = scanner.nextInt();
        }
        catch(InputMismatchException e){
            System.out.println("The input was not an integer. Returning to main menu...");
            scanner.nextLine(); //consume newline
            return;
        }
        scanner.nextLine(); // consume newline
        if (index < 1 || index > questions.size()) {
            System.out.println("Invalid question number.");
            return;
        }

        questions.remove(index - 1);
        System.out.println("Question removed successfully.");
    }

    /**
     * This method will list all the questions that have been loaded from questions.dat or added after the fact so that
     * the user can see them. This is done on separate lines
     */
    public void listQuestions() {
        if (questions.isEmpty()) {
            System.out.println("No questions available.");
            return;
        }

        for (int i = 0; i < questions.size(); i++) {
            System.out.println("Question " + (i + 1) + ": " + questions.get(i).getQuestionText());
        }
    }
}