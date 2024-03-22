package src.anotherLog;

import src.anotherLog.QuestionAnswerRecord;

import java.util.ArrayList;
import java.util.List;

/**
 * This class records the record of one user's one test.
 * This class will be stored locally as a .txt record file.
 * This class contains testId and the question and answer records.
 */
public class TestRecord {
    private int testId;
    private final List<QuestionAnswerRecord> questionAnswerRecords;

    public TestRecord() {
        this.questionAnswerRecords = new ArrayList<>();
    }

    public List<QuestionAnswerRecord> getQuestionAnswerRecords() {
        return questionAnswerRecords;
    }

    public void add(QuestionAnswerRecord questionAnswerRecord) {
        this.questionAnswerRecords.add(questionAnswerRecord);
    }

    public int getTestId() {
        return testId;
    }

    public void setTestId(int testId) {
        this.testId = testId;
    }

    public boolean isEmpty() {
        return this.questionAnswerRecords.isEmpty();
    }
}
