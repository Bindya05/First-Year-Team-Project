package src.quiz_system;

import java.util.ArrayList;
import java.util.List;

/**
 * This class is used to display a revision quiz to the user. It will show unseen questions to the user get the score
 * of what the user gets right from the unseen questions, then it will show the user questions they previously got
 * wrong and display the score and then display the final score
 * @author Indya Ware
 */
public class Revision {
    private List<src.quiz_system.Question> usersIncorrectQuestions;
    private List<src.quiz_system.Question> questions;
    private int score;
    private List<src.quiz_system.Question> unseenQuestions;


    /**
     * This is the constructor method of the Revision class. Gets arrays for the unseen and the incorrect questions and
     * set the score to 0 to start with
     * @param questions A list of all the questions loaded from questions.dat from the question manager
     * @author Indya Ware
     */
    public Revision(List<src.quiz_system.Question> questions){
        this.questions = questions;
        this.usersIncorrectQuestions = new ArrayList<>();
        this.unseenQuestions = new ArrayList<>();
        this.score = 0;
    }

    /**
     * This is the first method to be run (run in Question Manager class). This method is used to split all questions
     * into unseen and questions the user got incorrect before then runs the quiz
     * @author Indya Ware
     */
    public void startRevision() {
        // Create a new user
        src.quiz_system.Multi_user user = src.quiz_system.Multi_user.getInstance();
        // Get the users incorrect questions
        usersIncorrectQuestions = user.loadIncorrectQuestions();
        // Loops through all questions loaded from questions.dat and compares it to the users incorrect questions
        for (src.quiz_system.Question question :  questions) {
            // boolean value which will change if the user has got the current question wrong before
            boolean found = false;
            String questionName = question.getQuestionText();
            for (src.quiz_system.Question incorrectQuestion : usersIncorrectQuestions) {
                String questionNameIncorrect = incorrectQuestion.getQuestionText();
                // checks if the questions are the same
                if (questionName.equals(questionNameIncorrect)) {
                    // If they are we go to the next question
                    found = true;
                    break;
                }
            }
            //If the question isn't in the users list of incorrect question it adds to the unseen array
            if (!found) {
                unseenQuestions.add(question);
            }
        }
        // Introduces the user to the revision quiz and uses the users name
        System.out.println("Welcome to the revision quiz "+ user.getFullName());
        System.out.println("The First part of the quiz will show unseen questions or questions you have got " +
                "correct before");
        System.out.println("The Second part of the quiz will show questions you have got wrong before if no questions " +
                "are given it will just display the score at the end");
        System.out.println("All questions you get wrong in this quiz will also be saved");
        System.out.println();
        // Runs the first part of the quiz with unseen questions
        displayUnseenQuestions(unseenQuestions, user);
        // Runs the second part of the quiz with the users incorrect questions
        displayIncorrectQuestions(usersIncorrectQuestions, user);
        // Runs a method to display the final score
        displayScore();
        System.out.println();
    }

    /**
     * This method is used to tell the user it the end of the quiz and display the users final score after both parts
     * of the quiz
     * @author Indya Ware
     */
    private void displayScore() {
        // Message to the user that it is the end of the revision quiz
        System.out.println("This is the end of the Revision Quiz.");
        // Displays the users final score
        System.out.println("Your final score is: " + score);
    }

    /**
     * This method will run the first part of the quiz which shows the unseen questions loaded from in the
     * QuestionManager class
     * @param unseenQuestions A list of unseen questions from the startRevision method of this class
     * @param user An instance of the user using the Multi_User class, used to save the questions the user gets wrong
     *                   to their file
     * @author Indya Ware
     */
    private void displayUnseenQuestions(List<src.quiz_system.Question> unseenQuestions, src.quiz_system.Multi_user user) {
        // Tells the user this is the first part of the quiz
        System.out.println("Part One: Unseen Questions");
        System.out.println("--------------------------");
        // Creates a new quiz object to run the unseen questions through
        src.quiz_system.Quiz quiz = new src.quiz_system.Quiz(unseenQuestions);
        quiz.RunQuiz(user);
        // Adds the score after the users taken the quiz to the score field which will be the users final score
        score += quiz.getScore();
        System.out.println();
    }

    /**
     * This method will run the second part of the quiz which shows the users previously incorrect questions loaded
     * from in the unique file using the Multi_User class
     * @param usersIncorrectQuestions A list of questions from the users file loaded using the Multi_user classes
     *                                method
     * @param user An instance of the user using the Multi_User class, used to save the questions the user gets wrong
     *             to their file
     * @author Indya Ware
     */
    private void displayIncorrectQuestions(List<src.quiz_system.Question> usersIncorrectQuestions, src.quiz_system.Multi_user user) {
        // Tells the user this is the second part of the quiz
        System.out.println("Part Two: Previously Failed Questions");
        System.out.println("-------------------------------------");
        // Creates a new quiz object to run the incorrect questions through
        src.quiz_system.Quiz quiz = new src.quiz_system.Quiz(usersIncorrectQuestions);
        quiz.RunQuiz(user);
        // Adds the score after the users taken the quiz to the score field which will be the users final score
        score += quiz.getScore();
        System.out.println();
    }


}
