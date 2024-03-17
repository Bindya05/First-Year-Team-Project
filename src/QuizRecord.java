package src;

import java.io.Serializable;
import java.util.List;

public class QuizRecord implements Serializable {
    private String userId;
    private String quizId;
    private long totalTime; // 测验总时间，以秒为单位
    private int score;
    private boolean isPass;
    private List<Question> questions; // 包含用户答案的问题列表

    // 构造函数
    public QuizRecord(String userId, String quizId, long totalTime, int score, List<Question> questions) {
        this.userId = userId;
        this.quizId = quizId;
        this.totalTime = totalTime;
        this.score = score;
        this.questions = questions;
        this.isPass = score >= calculatePassScore(questions); // 假设分数大于等于40%的题目正确即为通过
    }

    private int calculatePassScore(List<Question> questions) {
        // 假设每题1分，通过分数为总题数的40%
        int totalQuestions = questions.size();
        return (int) Math.ceil(totalQuestions * 0.4);
    }

    // Getter和Setter方法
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

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setQuizId(String quizId) {
        this.quizId = quizId;
    }

    public void setTotalTime(long totalTime) {
        this.totalTime = totalTime;
    }

    public void setScore(int score) {
        this.score = score;
        this.isPass = score >= calculatePassScore(this.questions); // 更新分数时重新计算是否通过
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
        this.isPass = this.score >= calculatePassScore(questions); // 更新问题列表时重新计算是否通过
    }
}
