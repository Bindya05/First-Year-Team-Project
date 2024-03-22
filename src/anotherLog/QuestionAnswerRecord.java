package src.anotherLog;

/**
 * This class record the all question and answer records to be saved locally.
 * It contains question id, question content, user's answer of this question, correct answer of this question and the time consumed by user.
 * This class will be stored locally in txt file.
 */
public class QuestionAnswerRecord {
    private int questionId;
    private String questionContent;
    private String answer;
    private String rightAnswer;
    private long consumeTime;

    public QuestionAnswerRecord(int questionId, String questionContent, String answer, String rightAnswer, long consumeTime) {
        this.questionId = questionId;
        this.questionContent = questionContent;
        this.answer = answer;
        this.rightAnswer = rightAnswer;
        this.consumeTime = consumeTime;
    }

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public String getQuestionContent() {
        return questionContent;
    }

    public void setQuestionContent(String questionContent) {
        this.questionContent = questionContent;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getRightAnswer() {
        return rightAnswer;
    }

    public void setRightAnswer(String rightAnswer) {
        this.rightAnswer = rightAnswer;
    }

    public long getConsumeTime() {
        return consumeTime;
    }

    public void setConsumeTime(long consumeTime) {
        this.consumeTime = consumeTime;
    }
}