import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*;

class Question implements Serializable{
    private String questionText;
    private List<String> options;
    private List<String> correctAnswers;
    private String userAnswer;

    public Question(String questionText, List<String> options, List<String> correctAnswers) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswers = correctAnswers;
        this.userAnswer = "";
    }

    // 添加问题选项 adding option
    public void addOption(String option) {
        options.add(option);
    }

    // 修改问题选项 modifying option
    public void modifyOption(int index, String newOption) {
        if (index >= 0 && index < options.size()) {
            options.set(index, newOption);
        }
    }

    // 删除问题选项 removing option
    public void removeOption(int index) {
        if (index >= 0 && index < options.size()) {
            options.remove(index);
        }
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    // 添加正确答案 add correct answer
    public void addCorrectAnswer(String answer) {
        correctAnswers.add(answer);
    }

    // 修改用户答案 modifying answer
    public void setUserAnswer(String answer) {
        userAnswer = answer;
    }

    // 获取问题文本 get question test
    public String getQuestionText() {
        return questionText;
    }

    // 获取问题选项 get options
    public List<String> getOptions() {
        return options;
    }

    // 获取正确答案 get correct answers
    public List<String> getCorrectAnswers() {
        return correctAnswers;
    }

    // 获取用户答案 get user answer
    public String getUserAnswer() {
        return userAnswer;
    }

}




public class QuestionManager {
    private List<Question> questions;
    private static Scanner scanner = new Scanner(System.in);

    public List<Question> getQuestions() {
        return questions;
    }

    public QuestionManager() {
        questions = new ArrayList<>();

    }
    // 从文件加载问题 load question from file
    public void loadQuestionsFromFile() {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("questions.dat"))) {
            questions = (List<Question>) inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            // 文件不存在或读取失败时，忽略错误
        }
    }

    // 将问题保存到文件 save question to file
    private void saveQuestionsToFile() {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("questions.dat"))) {
            outputStream.writeObject(questions);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // 添加问题 add question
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
    // 修改问题 modify question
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

    // 删除问题 remove question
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

    // 列出所有问题 list all questions
    public void listQuestions() {
        if (questions.isEmpty()) {
            System.out.println("No questions available.");
            return;
        }

        for (int i = 0; i < questions.size(); i++) {
            System.out.println("Question " + (i + 1) + ": " + questions.get(i).getQuestionText());
        }
    }


    public static void main(String[] args) {
        QuestionManager questionManager = new QuestionManager();

        questionManager.loadQuestionsFromFile();

        while (true) {
            System.out.println("1. Add Question");
            System.out.println("2. Modify Question");
            System.out.println("3. Remove Question");
            System.out.println("4. List Questions");
            System.out.println("5. Exit and sava questions");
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
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }
}