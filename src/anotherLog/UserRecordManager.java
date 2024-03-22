package src.anotherLog;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

/**
 * This class contains the functions to manage the read and write of user's test records.
 */
public class UserRecordManager {

    public static int PASS_SCORE = 60;
    public static final String PLEASE_INPUT_PROMPT = "Please input your command:";
    public static final String WRONG_COMMAND_PROMPT = "Wrong command, please input again.";
    public static final String NOT_EXIST_USER_TEST = "Not exist user test.";
    public static final String COMMAND_lIST = "This is Command List\n" +
            "Command1: passScore {value}\n  Sample: passScore 60\n  Effect: This command helps us update the PASS value threshold\n  (The Default Pass Score Is 60)\n" +
            "Command2: abstract\n  Effect: This command will show a short summary of all users\n" +
            "Command3: detail {username} {testId}\n  Sample: Zeyu_Ma_2802 3\n  (username ({firstname}{lastname}{birthday}) + testId)\n  Effect: This command helps user get a more detailed review of quiz\n" +
            "The log of user's test will be store locally in the file user-{username}.txt\n";
    /**
     * get all usernames from disk
     *
     * @return username's list
     */
    public static List<String> getAllUsernames() {
        List<String> usernames = new ArrayList<>();
        File currDir = new File("./");
        for (File file : Objects.requireNonNull(currDir.listFiles())) {
            String fileName = file.getName();
            if (file.isFile() && fileName.startsWith("user-") && fileName.endsWith(".txt")) {
                usernames.add(fileName.split("-")[1].split("\\.")[0]);
            }
        }
        return usernames;
    }

    /**
     * read one user's test records from local disk file
     *
     * @param username
     * @return test record's list
     */
    public static List<TestRecord> readUserTestRecords(String username) {
        List<TestRecord> testRecords = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("user-" + username + ".txt"));
            String line;
            TestRecord testRecord = new TestRecord();
            int questionId = 0;
            long consumeTime = 0;
            String questionContent = "";
            String answer = "";
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Test-")) {
                    int testId = Integer.parseInt(line.split("-")[1].split(":")[0]);
                    if (!testRecord.isEmpty()) {
                        testRecords.add(testRecord);
                        testRecord = new TestRecord();
                        testRecord.setTestId(testId);
                    } else {
                        testRecord.setTestId(testId);
                    }
                } else if (line.startsWith("Question-")) {
                    questionId = Integer.parseInt(line.split("-")[1].split(":")[0]);
                    questionContent = line.split("\\[")[1].split("]")[0];
                } else if (line.startsWith("ConsumeTime:")) {
                    consumeTime = Long.parseLong(line.split(":")[1]);
                } else if (line.startsWith("Answer-")) {
                    answer = line.split(":")[1];
                } else if (line.startsWith("RightAnswer-")) {
                    String rightAnswer = line.split(":")[1];
                    testRecord.add(new QuestionAnswerRecord(questionId, questionContent, answer, rightAnswer, consumeTime));
                }
            }
            if (!testRecord.isEmpty()) {
                testRecords.add(testRecord);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return testRecords;
    }

    /**
     * read the user's test record by testId
     *
     * @param username
     * @param testId
     * @return one test record
     */
    public static TestRecord readUserTestRecordByTestId(String username, int testId) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("user-" + username + ".txt"));
            String line;
            TestRecord testRecord = new TestRecord();
            int questionId = 0;
            long consumeTime = 0;
            String questionContent = "";
            String answer = "";
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Test-")) {
                    int currTestId = Integer.parseInt(line.split("-")[1].split(":")[0]);
                    if (!testRecord.isEmpty()) {
                        if (testRecord.getTestId() == testId) {
                            return testRecord;
                        }
                        testRecord = new TestRecord();
                        testRecord.setTestId(currTestId);
                    } else {
                        testRecord.setTestId(currTestId);
                    }
                } else if (line.startsWith("Question-")) {
                    questionId = Integer.parseInt(line.split("-")[1].split(":")[0]);
                    questionContent = line.split("\\[")[1].split("]")[0];
                } else if (line.startsWith("ConsumeTime:")) {
                    consumeTime = Long.parseLong(line.split(":")[1]);
                } else if (line.startsWith("Answer-")) {
                    answer = line.split(":")[1];
                } else if (line.startsWith("RightAnswer-")) {
                    String rightAnswer = line.split(":")[1];
                    testRecord.add(new QuestionAnswerRecord(questionId, questionContent, answer, rightAnswer, consumeTime));
                }
            }
            if (testRecord.getTestId() == testId) {
                return testRecord;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    /**
     * write one user's question and answer record into disk file
     *
     * @param username
     * @param questionAnswerRecords
     */
    public static void writeUserTestRecord(String username, List<QuestionAnswerRecord> questionAnswerRecords) {
        try {
            File userFile = new File("user-" + username + ".txt");
            int maxTestId = 0;
            if (userFile.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(userFile));
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("Test-")) {
                        int currTestId = Integer.parseInt(line.split("-")[1].split(":")[0]);
                        maxTestId = Math.max(currTestId, maxTestId);
                    }
                }
            } else {
                userFile.createNewFile();
            }
            int newTestId = maxTestId + 1;
            BufferedWriter writer = new BufferedWriter(new FileWriter(userFile, true));
            writer.write(String.format("Test-%d:%n", newTestId));
            for (QuestionAnswerRecord questionAnswerRecord : questionAnswerRecords) {
                writer.write(String.format("Question-%d:[%s]%n", questionAnswerRecord.getQuestionId(), questionAnswerRecord.getQuestionContent()));
                writer.write(String.format("ConsumeTime:%d%n", questionAnswerRecord.getConsumeTime()));
                writer.write(String.format("Answer-%d:%s%n", questionAnswerRecord.getQuestionId(), questionAnswerRecord.getAnswer()));
                writer.write(String.format("RightAnswer-%d:%s%n", questionAnswerRecord.getQuestionId(), questionAnswerRecord.getRightAnswer()));
            }
            writer.flush();
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * run the function by input commands
     * @param args
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String commandLine = "";
        while (!commandLine.equals("exit")) {
            System.out.print(COMMAND_lIST);
            System.out.print(PLEASE_INPUT_PROMPT);
            commandLine = scanner.nextLine();
            String[] commands = commandLine.split(" ");
            try {
                switch (commands[0]) {
                    case "abstract":
                        printAllResult();
                        break;
                    case "detail":
                        if (commands.length != 3) {
                            System.out.println(WRONG_COMMAND_PROMPT);
                            continue;
                        } else {
                            String username = commands[1];
                            int testId = Integer.parseInt(commands[2]);
                            printDetailResult(username, testId);
                        }
                        break;
                    case "passScore":
                        if (commands.length != 2) {
                            System.out.println(WRONG_COMMAND_PROMPT);
                            continue;
                        } else {
                            int score = Integer.parseInt(commands[1]);
                            updateScore(score);
                        }
                        break;
                    default:
                        System.out.println(WRONG_COMMAND_PROMPT);
                }
            } catch (Exception e) {
                System.out.println(WRONG_COMMAND_PROMPT);
            }
        }
    }

    /**
     * change the pass score
     * @param score
     */
    private static void updateScore(int score) {
        PASS_SCORE = score;
        System.out.printf("The pass score threshold has already been updated to %d%n", score);
    }

    /**
     * show user's summary of test
     */
    private static void printAllResult() {
        List<String> usernameList = getAllUsernames();
        for (String username : usernameList) {
            List<TestRecord> testRecords = readUserTestRecords(username);
            int passCount = 0;
            int allTime = 0;
            double allScore = 0;
            List<ResultRecord> resultRecords = new ArrayList<>();
            for (TestRecord testRecord : testRecords) {
                int correctCount = 0;
                long totalTime = 0;
                for (QuestionAnswerRecord questionAnswerRecord : testRecord.getQuestionAnswerRecords()) {
                    totalTime += questionAnswerRecord.getConsumeTime();
                    if (questionAnswerRecord.getAnswer().equals(questionAnswerRecord.getRightAnswer())) {
                        correctCount++;
                    }
                }
                double score = correctCount * 1.0 / testRecord.getQuestionAnswerRecords().size();
                allScore += score;
                if (score * 100 >= PASS_SCORE) {
                    passCount++;
                }
                allTime += totalTime;
                resultRecords.add(new ResultRecord(testRecord.getTestId(), totalTime, score, score * 100 >= PASS_SCORE));
            }
            System.out.println("====== " + "User " + username + " Test Report ======");
            System.out.printf("Average Consumed Time: %.2f ms%n", allTime * 1.0 / testRecords.size());
            System.out.println("All Test Number: " + testRecords.size());
            System.out.println("All Passed Number: " + passCount);
            System.out.printf("Average Score: %.2f%n", allScore * 100 / testRecords.size());
            System.out.println("|\tTest Id\t|\tTime (ms)\t|\tScore\t|\tResult\t|");
            for (ResultRecord resultRecord : resultRecords) {
                System.out.printf("|\t%d\t|\t%d\t|\t%.2f\t|\t%s\t|%n", resultRecord.getTestId(), resultRecord.getConsumeTime(), resultRecord.getScore() * 100, resultRecord.isPass() ? "PASS" : "FAIL");
            }
        }
    }

    /**
     * show the details of user and test as a table
     *
     * @param username
     * @param testId
     */
    private static void printDetailResult(String username, int testId) {
        TestRecord testRecord = readUserTestRecordByTestId(username, testId);
        if (testRecord == null) {
            System.out.println(NOT_EXIST_USER_TEST);
            return;
        }
        System.out.println("====== " + "User " + username + " Test " + testId + " Detail Report ======");
        System.out.println("|\tQuestion Id\t|\tQuestion Content\t|\tAnswer\t|\tCorrect Answer\t|\tConsumed Time (ms)");
        for (QuestionAnswerRecord questionAnswerRecord : testRecord.getQuestionAnswerRecords()) {
            System.out.printf("|\t%d\t|\t%s\t|\t%s\t|\t%s\t|\t%d|%n", questionAnswerRecord.getQuestionId()
                    , questionAnswerRecord.getQuestionContent(), questionAnswerRecord.getAnswer(),
                    questionAnswerRecord.getRightAnswer(), questionAnswerRecord.getConsumeTime());
        }
    }
}