package src.quiz_system;

import java.io.Serializable;
import java.util.List;

/**
 * This is a class to record the log of quiz.
 */
public class QuizRecord implements Serializable {
    private String userId;
    private String quizId;
    private long totalTime; // Total quiz time in seconds
    private int score;
    private boolean isPass;
    private List<Question> questions; // List of questions including user answers

    // Constructor
    public QuizRecord(String userId, String quizId, long totalTime, int score, List<Question> questions) {
        this.userId = userId;
        this.quizId = quizId;
        this.totalTime = totalTime;
        this.score = score;
        this.questions = questions;
        this.isPass = score >= calculatePassScore(questions); // Assume passing if score is at least 40% of correct answers
    }

    private int calculatePassScore(List<Question> questions) {
        // Assume 1 point per question, pass score is 40% of total questions
        int totalQuestions = questions.size();
        return (int) Math.ceil(totalQuestions * 0.4);
    }

    // Getter and Setter methods
    public String getUserId() {
        return userId;
    }

    public String getQuizId() {
        return quizId;
    }

    public long getTotalTime() {
        return totalTime;
    }

    public int getScore() {
        return score;
    }

    public boolean isPass() {
        return isPass;
    }

    public List<Question> getQuestions() {
        return questions;
    }

}