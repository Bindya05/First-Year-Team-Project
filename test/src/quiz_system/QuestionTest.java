package src.quiz_system;

import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import src.quiz_system.Question;

import java.util.ArrayList;
import java.util.List;

/**
 * This class is the test class for method in Question class. It creates Question objects.
 * When executing method to object, it also does the same operation to the test variable and check whether test variable and attributes have the same value.
 * @author Everest(Yueran) Tian
 */
public class QuestionTest {
    static String question = "10 * 10 = ?";
    static String testQuestion;
    static String testUserAnswer;
    static List<String> options = new ArrayList<>();
    static List<String> checkOptions = new ArrayList<>();
    static List<String> correctAnswer = new ArrayList<>();
    List<String> testCorrectAnswer = new ArrayList<>();


    @BeforeClass
    public static void createObject() {
        options.add("1");
        options.add("10");
        options.add("100");
        options.add("1000");

        checkOptions.add("1");
        checkOptions.add("10");
        checkOptions.add("100");
        checkOptions.add("1000");

    }


    @Test
    public void addOption() {
        Question test = new Question(question, options, correctAnswer);
        test.addOption("10000");
        checkOptions.add("10000");
        Assert.assertEquals(checkOptions, test.getOptions());
    }

    @Test
    public void modifyOption() {
        Question test = new Question(question, options, correctAnswer);
        test.modifyOption(3, "100000");
        checkOptions.set(3, "100000");
        Assert.assertEquals(checkOptions, test.getOptions());
    }

    @Test
    public void removeOption() {
        Question test = new Question(question, options, correctAnswer);
        test.removeOption(3);
        checkOptions.remove(3);
        Assert.assertEquals(checkOptions, test.getOptions());
    }

    @Test
    public void setQuestionText() {
        Question test = new Question(question, options, correctAnswer);
        test.setQuestionText("1 * 10 = ?");
        testQuestion = "1 * 10 = ?";
        Assert.assertEquals(testQuestion, test.getQuestionText());
    }

    @Test
    public void addCorrectAnswer() {
        Question test = new Question(question, options, correctAnswer);
        test.addCorrectAnswer("10");
        testCorrectAnswer = new ArrayList<>();
        testCorrectAnswer.add("10");
        Assert.assertEquals(testCorrectAnswer, test.getCorrectAnswers());
    }

    @Test
    public void setUserAnswer() {
        Question test = new Question(question, options, correctAnswer);
        test.setUserAnswer("10");
        testUserAnswer = "10";
        Assert.assertEquals(testUserAnswer, test.getUserAnswer());
    }

    @Test
    public void getQuestionText() {
        Question test = new Question(question, options, correctAnswer);
        testQuestion = "1 * 10 =?";
        test.setQuestionText("1 * 10 =?");
        Assert.assertEquals(testQuestion, test.getQuestionText());
    }

    @Test
    public void getOptions() {
        Question test = new Question(question, options, correctAnswer);
        Assert.assertEquals(checkOptions, test.getOptions());
    }

    @Test
    public void getCorrectAnswers() {
        Question test = new Question(question, options, correctAnswer);
        testCorrectAnswer.add("10");
        Assert.assertEquals(testCorrectAnswer, test.getCorrectAnswers());

    }

    @Test
    public void getUserAnswer() {
        Question test = new Question(question, options, correctAnswer);
        test.setUserAnswer("10");
        Assert.assertEquals("10", test.getUserAnswer());
    }
}