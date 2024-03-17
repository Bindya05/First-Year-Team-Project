package src;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Summary implements Serializable {
    private Map<String, List<QuizRecord>> quizRecords; // 使用Map来根据userId存储QuizRecord列表

    public Summary() {
        this.quizRecords = new HashMap<>();
        loadQuizRecords(); // 加载已存在的测验记录
    }

    public void addQuizRecord(QuizRecord record) {
        // 将新的QuizRecord添加到对应用户ID的列表中
        quizRecords.computeIfAbsent(record.getUserId(), k -> new ArrayList<>()).add(record);
        saveQuizRecords(); // 保存更新后的记录到磁盘
    }

    // 生成并打印摘要报告的方法略

    // 查看特定测验的详细回顾的方法略

    private void saveQuizRecords() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("quizRecords.ser"))) {
            oos.writeObject(quizRecords);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadQuizRecords() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("quizRecords.ser"))) {
            Object readObject = ois.readObject();
            if (readObject instanceof Map) {
                quizRecords = (Map<String, List<QuizRecord>>) readObject;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No existing quiz records found. Starting fresh.");
        }
    }
    public void printSummaryForAllUsers() {
        for (String userId : quizRecords.keySet()) {
            List<QuizRecord> records = quizRecords.get(userId);
            if (records.isEmpty()) continue;

            long totalScore = records.stream().mapToInt(QuizRecord::getScore).sum();
            double averageScore = totalScore / (double) records.size();
            long passCount = records.stream().filter(QuizRecord::isPass).count();
            long totalTime = records.stream().mapToLong(QuizRecord::getTotalTime).sum();
            double averageTime = totalTime / (double) records.size();

            System.out.println("User ID: " + userId);
            System.out.println("Total Quizzes: " + records.size());
            System.out.println("Average Score: " + averageScore);
            System.out.println("Pass Count: " + passCount);
            System.out.println("Average Time (seconds): " + averageTime);
            System.out.println("Quizzes Taken:");

            // 打印每个Quiz的ID
            for (QuizRecord record : records) {
                System.out.println("\tQuiz ID: " + record.getQuizId() + ", Score: " + record.getScore() + ", Outcome: " + (record.isPass() ? "PASS" : "FAIL"));
            }

            System.out.println("----------------------------");
        }
    }

    public void printDetailedReview(String userId, String quizId) {
        List<QuizRecord> records = quizRecords.getOrDefault(userId, Collections.emptyList());
        QuizRecord record = records.stream()
                .filter(r -> r.getQuizId().equals(quizId))
                .findFirst()
                .orElse(null);

        if (record == null) {
            System.out.println("Quiz ID not found for the given user.");
            return;
        }

        // 创建一个QuestionManager对象
        QuestionManager questionManager = new QuestionManager();

        // 使用QuestionManager对象创建一个Quiz对象
        Quiz quiz = new Quiz(questionManager);

        // 获取总时间
        long totalTime = quiz.getTotalTime();

        System.out.println("Detailed Review for Quiz ID: " + quizId);
        System.out.println("Total Time: " + totalTime + " seconds");
        System.out.println("Score: " + record.getScore());
        System.out.println("Outcome: " + (record.isPass() ? "PASS" : "FAIL"));

        for (Question question : record.getQuestions()) {
            System.out.println("Question: " + question.getQuestionText());
            System.out.println("Your Answer: " + question.getUserAnswer());
            System.out.println("Correct Answer(s): " + String.join(", ", question.getCorrectAnswers()));
            System.out.println("----------------------------");
        }
    }



    // 其他必要的方法，比如生成摘要报告、查看详细回顾等
}
class Main {
    public static void main(String[] args) {
        // 实例化 QuestionManager，假设它会在构造时从文件中加载问题
        QuestionManager questionManager = new QuestionManager();

        // 创建并运行一个 Quiz 实例
        Quiz quiz = new Quiz(questionManager);
        quiz.runQuiz();

        // 获取用户信息
        Multi_user user = Multi_user.getInstance(); // 获取用户实例，包含用户信息

        // 创建一个 Summary 实例并添加测验记录
        Summary summary = new Summary();
        // 生成一个基于用户输入顺序和生日的简单用户ID和测验ID
        String userId = String.format("%s", user.getId());
        // 假设Multi_user有getId()方法或其他方式生成ID
        String quizId = userId + user.getBirthday(); // 假设Multi_user有getBirthday()方法获取用户生日

        long totalTime = quiz.getTotalTime(); // 假设总时间（秒），这应该是动态计算的
        int score = quiz.getScore(); // 获取测验分数
        List<Question> questions = quiz.getQuestions(); // 获取问题列表，包括用户答案

        QuizRecord record = new QuizRecord(userId, quizId, totalTime, score, questions);
        summary.addQuizRecord(record);

        // 打印所有用户的摘要报告
        summary.printSummaryForAllUsers();

        // 提供查看特定测验详细回顾的选项
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a quiz ID to view its detailed review, or type 'exit' to quit:");
        String input = scanner.nextLine();
        while (!input.equalsIgnoreCase("exit")) {
            summary.printDetailedReview(userId, input);
            System.out.println("Enter another quiz ID to view its detailed review, or type 'exit' to quit:");
            input = scanner.nextLine();
        }

        scanner.close();
    }
}