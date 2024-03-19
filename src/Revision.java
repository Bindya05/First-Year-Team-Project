package src;

import java.util.ArrayList;
import java.util.List;

public class Revision {
    private List<Question> usersIncorrectQuestions;
    private List<Question> questions;
    private int score;
    private List<Question> unseenQuestions;

    public Revision(List<Question> questions){
        this.questions = questions;
        this.usersIncorrectQuestions = new ArrayList<>();
        this.unseenQuestions = new ArrayList<>();
        this.score = 0;
    }


    public void startRevision() {
        Multi_user user = new Multi_user();
        usersIncorrectQuestions = user.loadIncorrectQuestions();
        for (Question question :  questions) {
            boolean found = false;
            String questionName = question.getQuestionText();
            for (Question incorrectQuestion : usersIncorrectQuestions) {
                String questionNameIncorrect = incorrectQuestion.getQuestionText();
                if (questionName.equals(questionNameIncorrect)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                unseenQuestions.add(question);
            }
        }
        System.out.println("Welcome to the revision quiz "+ user.getFullName());
        System.out.println("The First part of the quiz will show unseen questions or questions you have got " +
                "correct before");
        System.out.println("The Second part of the quiz will show questions you have got wrong before if no questions " +
                "are given it will just display the score at the end");
        System.out.println("All questions you get wrong in this quiz will also be saved");
        displayUnseenQuestions(unseenQuestions, user);
        displayIncorrectQuestions(usersIncorrectQuestions, user);
        displayScore();
    }

    private void displayScore() {
        System.out.println("This is the end of the Revision Quiz.");
        System.out.println("Your final score is: " + score);
    }

    private void displayUnseenQuestions(List<Question> unseenQuestions, Multi_user user) {
        System.out.println("Part One: Unseen Questions");
        System.out.println("--------------------------");
        Quiz quiz = new Quiz(unseenQuestions);
        quiz.RunQuiz(user);
        score += quiz.getScore();
    }

    private void displayIncorrectQuestions(List<Question> usersIncorrectQuestions, Multi_user user) {
        System.out.println("Part Two: Previously Failed Questions");
        System.out.println("-------------------------------------");
        Quiz quiz = new Quiz(usersIncorrectQuestions);
        quiz.RunQuiz(user);
        score += quiz.getScore();
    }


}
