package test;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Test;
import src.quiz_system.PenAndPaperGenerator;
import src.quiz_system.QuestionManager;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * A Class to perform JUnit Unit tests for the Pen and Paper quiz functionality
 */
public class PenAndPaperTest {
    /**
     * Tests that the generation code creates the two necessary files
     */
    @Test
    public void GeneratedFilesExist(){
        QuestionManager qm = new QuestionManager();
        qm.loadQuestionsFromFile();
        PenAndPaperGenerator.GeneratePaperQuiz(qm);
        File q = new File("questions.txt");
        File a = new File("answers.txt");
        Assert.assertTrue(q.isFile());
        Assert.assertTrue(a.isFile());
    }

    /**
     * Tests that files can be written to and safely deleted
     */
    @Test
    public void WritingTest(){
        try{
            FileWriter w = new FileWriter("PenAndPaperTest.txt");
            w.write("This is a test file that will be deleted after testing");
            w.close();
        }
        catch(IOException e){
            Assert.fail("Failed to open write to file");
        }

        File f = new File("PenAndPaperTest.txt");
        if(f.exists()){
            if(!f.delete()){
                Assert.fail("Could not delete file");
            }
        }
        else{
            Assert.fail("the file could not be found.");
        }
    }
}
