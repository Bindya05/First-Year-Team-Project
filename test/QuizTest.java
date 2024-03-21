import org.junit.Assert;
import org.junit.Test;
import quiz_system.Question;
import quiz_system.Quiz;

import java.util.ArrayList;
import java.util.List;

/**
 * This class tests part of the methods in Quiz class because other methods need inputting from user.
 */
public class QuizTest {

    @Test
    public void getScore() {
        String text1 = "2 + 2 = ?";
        List<String> option1 = new ArrayList<>();
        option1.add("4");
        option1.add("5");
        List<String> correctAnswer1 = new ArrayList<>();
        correctAnswer1.add("4");

        String text2 = "3 + 3 = ?";
        List<String> option2 = new ArrayList<>();
        option1.add("6");
        option1.add("7");
        List<String> correctAnswer2 = new ArrayList<>();
        correctAnswer1.add("6");
        Question question1 = new Question(text1, option1, correctAnswer1);
        Question question2 = new Question(text2, option2, correctAnswer2);
        ArrayList<Question> questions = new ArrayList<>();
        questions.add(question1);
        questions.add(question2);

        Quiz test = new Quiz(questions);
        Assert.assertEquals(0, test.getScore());
    }
}