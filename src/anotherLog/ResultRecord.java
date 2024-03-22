package src.anotherLog;

/**
 * This class record the result of one test.
 * It will not be stored locally. It will be computed when data file loaded.
 * It contains testId, the consumed time, the score and whether the user passed or failed.
 */
public class ResultRecord {
    private int testId;
    private long consumeTime;
    private double score;
    private boolean pass;

    public ResultRecord(int testId, long consumeTime, double score, boolean pass) {
        this.testId = testId;
        this.consumeTime = consumeTime;
        this.score = score;
        this.pass = pass;
    }

    public int getTestId() {
        return testId;
    }

    public void setTestId(int testId) {
        this.testId = testId;
    }

    public long getConsumeTime() {
        return consumeTime;
    }

    public void setConsumeTime(long consumeTime) {
        this.consumeTime = consumeTime;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public boolean isPass() {
        return pass;
    }

    public void setPass(boolean pass) {
        this.pass = pass;
    }
}
