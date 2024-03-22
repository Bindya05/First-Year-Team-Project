package src.quiz_system;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RevisionTest {
    static QuestionManager qm;

    /**
     * Sets up a new Multi_user file for testing and loads the question manager
     */
    @BeforeClass
    public static void LoadTestData(){
        qm = new QuestionManager();
        qm.loadQuestionsFromFile();
        Multi_user user = new Multi_user("Test", "User", "2512");
        user.addQuestion(new Question("test question", Arrays.asList("Option1", "Option2"), Arrays.asList("Option2")));

        user.saveIncorrectQuestions();
    }

    /**
     * Test to check that the incorrect answers are properly loaded
     */
    @Test
    public void CheckCorrectUserAnswers(){
        Multi_user user = new Multi_user("Test", "User", "2512");
        List<Question> userQuestions = user.loadIncorrectQuestions();
        //List<Question> allQuestions = qm.getQuestions();
        Assert.assertTrue(userQuestions.size() > 0);
    }

    /**
     * Cleans up the test files
     */
    @AfterClass
    public static void CleanUpTest(){
        File f = new File("TestUser2512.txt");
        if(f.exists()) {
            f.delete();
        }
    }
}
