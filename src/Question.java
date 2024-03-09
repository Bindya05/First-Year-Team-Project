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

    // 添加问题选项的方法
    public void addOption(String option) {
        options.add(option);
    }

    // 修改问题选项的方法
    public void modifyOption(int index, String newOption) {
        if (index >= 0 && index < options.size()) {
            options.set(index, newOption);
        }
    }

    // 删除问题选项的方法
    public void removeOption(int index) {
        if (index >= 0 && index < options.size()) {
            options.remove(index);
        }
    }

    // 设置问题文本的方法
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    // 添加正确答案的方法
    public void addCorrectAnswer(String answer) {
        correctAnswers.add(answer);
    }

    // 修改用户答案的方法
    public void setUserAnswer(String answer) {
        userAnswer = answer;
    }

    // 获取问题文本的方法
    public String getQuestionText() {
        return questionText;
    }

    // 获取问题选项的方法
    public List<String> getOptions() {
        return options;
    }

    // 获取正确答案的方法
    public List<String> getCorrectAnswers() {
        return correctAnswers;
    }

    // 获取用户答案的方法
    public String getUserAnswer() {
        return userAnswer;
    }
}
