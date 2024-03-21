package src.quiz_system;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/**
 * This class represents a question in a quiz. It contains the question text, options, correct answers,
 * and the user's answer.
 */
public class Question implements Serializable {
    private String questionText;
    private List<String> options;
    private List<String> correctAnswers;
    private String userAnswer;

    /**
     * Constructs a Question object with the specified question text, options, and correct answers.
     * @param questionText The text of the question.
     * @param options The list of options for the question.
     * @param correctAnswers The list of correct answers for the question.
     */
    public Question(String questionText, List<String> options, List<String> correctAnswers) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswers = correctAnswers;
        this.userAnswer = "";
    }


    /**
     * Adds a new option to the question.
     * @param option The option to be added.
     */
    public void addOption(String option) {
        options.add(option);
    }

    /**
     * Modifies an existing option at the specified index.
     * @param index The index of the option to be modified.
     * @param newOption The new option to replace the existing one.
     */
    public void modifyOption(int index, String newOption) {
        if (index >= 0 && index < options.size()) {
            options.set(index, newOption);
        }
    }

    @Override
    public boolean equals(Object obj){
        return hashCode() == obj.hashCode();
    }

    @Override
    public int hashCode(){
        return Objects.hash(questionText, correctAnswers, options);
    }

    /**
     * Removes an option at the specified index.
     * @param index The index of the option to be removed.
     */
    public void removeOption(int index) {
        if (index >= 0 && index < options.size()) {
            options.remove(index);
        }
    }

    /**
     * Sets the text of the question.
     * @param questionText The new text of the question.
     */
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    /**
     * Adds a correct answer to the question.
     * @param answer The correct answer to be added.
     */
    public void addCorrectAnswer(String answer) {
        correctAnswers.add(answer.toLowerCase().trim());
    }

    /**
     * Sets the user's answer to the question.
     * @param answer The user's answer to be set.
     */
    public void setUserAnswer(String answer) {
        userAnswer = answer;
    }

    /**
     * Retrieves the text of the question.
     * @return The text of the question.
     */
    public String getQuestionText() {
        return questionText;
    }

    /**
     * Retrieves the list of options for the question.
     * @return The list of options.
     */
    public List<String> getOptions() {
        return options;
    }

    /**
     * Retrieves the list of correct answers for the question.
     * @return The list of correct answers.
     */
    public List<String> getCorrectAnswers() {
        return correctAnswers;
    }

    /**
     * Retrieves the user's answer to the question.
     * @return The user's answer.
     */
    public String getUserAnswer() {
        return userAnswer;
    }
}
