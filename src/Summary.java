package src;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Summary implements Serializable {
    // Use a Map to store lists of QuizRecord objects by userId
    private Map<String, List<QuizRecord>> quizRecords;

    public Summary() {
        this.quizRecords = new HashMap<>();
        loadQuizRecords(); // Load existing quiz records
    }

    public void addQuizRecord(QuizRecord record) {
        // Add a new QuizRecord to the list associated with the user's ID
        quizRecords.computeIfAbsent(record.getUserId(), k -> new ArrayList<>()).add(record);
        saveQuizRecords(); // Save updated records to disk
    }

    // Methods to generate and print summary reports are omitted

    // Methods to view detailed review of a specific quiz are omitted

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
        System.out.println("Loaded quiz records: " + quizRecords);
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

        // Create an instance of QuestionManager
        QuestionManager questionManager = new QuestionManager();
        // Create an instance of Summary
        Summary summary = new Summary();
        // Use the new constructor for Quiz
        Quiz quiz = new Quiz(questionManager, summary);

        // Get total time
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

    public void printAllUserIdsAndQuizIds() {
        System.out.println("Available User IDs and their Quiz IDs:");
        for (Map.Entry<String, List<QuizRecord>> entry : quizRecords.entrySet()) {
            String userId = entry.getKey();
            List<QuizRecord> records = entry.getValue();
            System.out.println("User ID: " + userId);
            for (QuizRecord record : records) {
                System.out.println("\tQuiz ID: " + record.getQuizId());
            }
            System.out.println("----------------------------");
        }
    }

    // Other necessary methods, such as generating summary reports, viewing detailed reviews, etc.
}
