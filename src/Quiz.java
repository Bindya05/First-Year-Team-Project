package src;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;


public class Quiz {
    private List<Question> incorrectQuestions;
    private List<Question> questions;
    private int score;
    private Scanner scanner;
    private long totalTime;
    private Summary summary;
    /**
     * Constructor for the quiz class, which will run a quiz for the user
     * @param qm Is an instance of the QuestionManager class used to access the questions for the quiz
     */
    // 新增方法：保存测验结果到文件

    public Quiz(QuestionManager qm, Summary summary) {
        this.questions = qm.getQuestions();
        this.incorrectQuestions = new ArrayList<>();
        this.score = 0;
        this.scanner = new Scanner(System.in);
        this.totalTime = 0;
        this.summary = summary;
        QuestionManager.loadQuestionsFromFile();
    }

    /**
     * Retrieves the user's answer for a given question.
     * @param question The question for which the user's answer is requested.
     * @return The user's answer as a String.
     */
    private String getUserAnswer(Question question) {
        if (question.getCorrectAnswers().size() == 1) {
            // For single-choice and free response questions
            System.out.print("Enter your answer: ");
        } else {
            // For multiple-choice questions
            System.out.print("Enter your answer(s) separated by commas (e.g., 1,2): ");
        }
        return scanner.nextLine();
    }

    /**
     * Checks if the user's answer for a given question is correct.
     * @param question The question to check.
     * @param userAnswerInput The user's answer input as a String.
     * @return true if the user's answer is correct, otherwise false.
     */
    private boolean isAnswerCorrect(Question question, String userAnswerInput) {

        String[] userAnswersArray = userAnswerInput.split("\\s*,\\s*");
        List<String> userAnswers = new ArrayList<>(Arrays.asList(userAnswersArray));


        List<String> processedUserAnswers = new ArrayList<>();
        for (String userAnswer : userAnswers) {
            processedUserAnswers.add(userAnswer.toLowerCase().trim());
        }


        return processedUserAnswers.containsAll(question.getCorrectAnswers());
    }

    /**
     * This is the main function used to run the quiz. It takes each question from the files used in QuestionManager
     * and prints them out to the user. Tells the user whether they are correct or not and keeps score at the end
     * returns the score to the user
     */
    public void RunQuiz() {
        long startTime = System.currentTimeMillis();

        // Add student information input before starting the exam
        System.out.println("Please enter your information before starting the test.");
        Multi_user user = Multi_user.getInstance();

        for (Question question :  questions) {
            System.out.println(question.getQuestionText());
            List<String> options = question.getOptions();

            // Display options
            for (int i = 0; i < options.size(); i++) {
                System.out.println((i + 1) + ". " + options.get(i));
            }

            // Get user's answer
            String userAnswer = getUserAnswer(question);

            // Check if user's answer is correct
            if (isAnswerCorrect(question, userAnswer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Incorrect!");
                incorrectQuestions.add(question);
            }
        }

        long endTime = System.currentTimeMillis(); // End time of the quiz
        totalTime = endTime - startTime; // Calculate the total time of the quiz

        System.out.println("Test completed! Your score: " + score + "/" + questions.size());
        System.out.println("Total time taken: " + totalTime + " milliseconds.");

        System.out.println("Test completed! Your score: " + score + "/" + questions.size());
        if (!incorrectQuestions.isEmpty()) {
            System.out.println("Incorrect Questions:");
            for (Question incorrectQuestion : incorrectQuestions) {
                System.out.println("Question: " + incorrectQuestion.getQuestionText());
                System.out.println("Options: " + incorrectQuestion.getOptions());
                System.out.println("Correct Answer(s): " + incorrectQuestion.getCorrectAnswers());
            }
        }

        String userId = user.getId(); // Get the user ID
        String quizId = "Quiz_" + System.currentTimeMillis(); // Generate a quiz ID based on the current time or use another method

// Create a QuizRecord object
        QuizRecord quizRecord = new QuizRecord(userId, quizId, totalTime / 1000, score, questions); // Note: convert total time to seconds

// Call method to save quiz results
        saveQuizResult(quizRecord);
    }
    private void saveQuizResult(QuizRecord quizRecord) {
        // Directly use the Summary instance to add and save the quiz record
        this.summary.addQuizRecord(quizRecord);
    }




    public int getScore() {
        return score;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public long getTotalTime() {
        return totalTime;
    }

}
