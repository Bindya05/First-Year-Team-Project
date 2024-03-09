package src;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Test {
    private QuestionManager questionManager;
    private Scanner scanner;

    public Test() {
        questionManager = new QuestionManager();
        scanner = new Scanner(System.in);
        questionManager.loadQuestionsFromFile();
    }

    public void startTest() {
        List<Question> questions = questionManager.getQuestions();
        int score = 0;
        List<Question> incorrectQuestions = new ArrayList<>();

        System.out.println("Welcome to the Test!");

        for (Question question : questions) {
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

        System.out.println("Test completed! Your score: " + score + "/" + questions.size());
        if (!incorrectQuestions.isEmpty()) {
            System.out.println("Incorrect Questions:");
            for (Question incorrectQuestion : incorrectQuestions) {
                System.out.println("Question: " + incorrectQuestion.getQuestionText());
                System.out.println("Options: " + incorrectQuestion.getOptions());
                System.out.println("Correct Answer(s): " + incorrectQuestion.getCorrectAnswers());
            }
        }

        //Matthew: Adding my own test code for the Paper quiz generation here ;P
        PenAndPaperGenerator.GeneratePaperQuiz(questionManager);
    }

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

    private boolean isAnswerCorrect(Question question, String userAnswerInput) {
        // 使用正则表达式来匹配用户输入的数字和逗号，忽略大小写和空格
        String[] userAnswersArray = userAnswerInput.split("\\s*,\\s*");
        List<String> userAnswers = new ArrayList<>(Arrays.asList(userAnswersArray));

        // 将用户答案转换为小写，并去除空格
        List<String> processedUserAnswers = new ArrayList<>();
        for (String userAnswer : userAnswers) {
            processedUserAnswers.add(userAnswer.toLowerCase().trim());
        }

        // 检查用户答案是否包含所有正确答案
        return processedUserAnswers.containsAll(question.getCorrectAnswers());
    }


    public static void main(String[] args) {
        Test test = new Test();
        test.startTest();
    }
}
