package src;
import java.io.Serializable;
import java.util.List;



public class Question implements Serializable {
    private String questionText;
    private List<String> options;
    private List<String> correctAnswers;
    private String userAnswer;

    public Question(String questionText, List<String> options, List<String> correctAnswers) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswers = correctAnswers;
        this.userAnswer = "";
    }

    //
    public void addOption(String option) {
        options.add(option);
    }

    //
    public void modifyOption(int index, String newOption) {
        if (index >= 0 && index < options.size()) {
            options.set(index, newOption);
        }
    }

    //
    public void removeOption(int index) {
        if (index >= 0 && index < options.size()) {
            options.remove(index);
        }
    }

    //
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    //
    public void addCorrectAnswer(String answer) {
        correctAnswers.add(answer);
    }


    public void setUserAnswer(String answer) {
        userAnswer = answer;
    }


    public String getQuestionText() {
        return questionText;
    }


    public List<String> getOptions() {
        return options;
    }


    public List<String> getCorrectAnswers() {
        return correctAnswers;
    }


    public String getUserAnswer() {
        return userAnswer;
    }
}
