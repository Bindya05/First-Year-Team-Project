package src;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import src.QuestionManager;
import src.Question;


/**
 * This Class is created to generate a Pen and Paper version of the quiz
 */
public class PenAndPaperGenerator {
    /**
     * Generates two files and saves them at "Questions.txt" and "Answers.txt"
     * @param questionManager The QuestionManager Instance that contains the quiz
     */
    public static void GeneratePaperQuiz(QuestionManager questionManager){
        //initialise string contents for both files
        String questionPaper = "", answerPaper = "";

        questionPaper += "Quiz Question Paper\n";
        questionPaper += "===================\n\n";

        answerPaper += "Quiz Answer Paper\n";
        answerPaper += "=================\n\n";

        List<Question> questions = questionManager.getQuestions();

        //go through each question and add the string output to the question and answer papers
        for(int i = 0; i < questions.size(); i++){
            Question q = questions.get(i);
            questionPaper += "Question " + (i + 1) + ")\n";
            questionPaper += q.getQuestionText() + "\n";
            questionPaper += "-".repeat(q.getQuestionText().length()) + "\n";

            for(String option : q.getOptions()){
                questionPaper += "[ ]  " + option + "\n";
            }

            questionPaper += "\n\n";

            answerPaper += "Question " + (i + 1) + ")\n";
            answerPaper += q.getQuestionText() + "\n";
            answerPaper += "-".repeat(q.getQuestionText().length()) + "\n";

            List<String> correctOptions = q.getCorrectAnswers();
            if(correctOptions.size() == 1){
                answerPaper += "Correct Answer:  " + correctOptions.get(0);
            }
            else{
                answerPaper += "Correct Answers:  " + correctOptions;
            }

            answerPaper += "\n\n\n";
        }

        //write both strings to separate files
        try {
            FileWriter questionFile = new FileWriter("Questions.txt");

            questionFile.write(questionPaper);
            questionFile.close();
        } catch (IOException e) {
            System.out.println("Could not create Questions.txt file.");
        }

        try {
            FileWriter answerFile = new FileWriter("Answers.txt");

            answerFile.write(answerPaper);
            answerFile.close();
        } catch (IOException e) {
            System.out.println("Could not create Answers.txt file.");
        }

    }
}
