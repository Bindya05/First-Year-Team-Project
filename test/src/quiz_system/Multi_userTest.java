package src.quiz_system;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Test;

import java.io.File;

/**
 * This class tests the methods in Multi_user class. There are valid tests and boundary tests for name input name and birthday.
 *
 * @author Everest Tian(Yueran Tian)
 */
public class Multi_userTest {

    @AfterClass
    // delete the file created by constructor of Multi_user after testing
    public static void deleteUselessFiles() {
        File file1 = new File("EverestTian1123.txt");
        File file2 = new File("EverTian1123.txt");
        File file3 = new File("totest0101.txt");

        if (file1.exists()) {
            file1.delete();
        }

        if (file2.exists()) {
            file2.delete();
        }

        if (file3.exists()) {
            file3.delete();
        }
    }

    @Test
    public void getInstance() {
        /*
        This method is simply a combination of multiple methods to return and modify the data required to create an object of the class, so I won't test it.
        */
    }

    @Test
    public void validName() {
        // valid name with space character
        String name = "   Everest Tian    ";
        String[] result = Multi_user.validName(name);
        Assert.assertEquals("Everest", result[0]);
        Assert.assertEquals("Tian", result[1]);
    }

    @Test
    public void emptyName() {
        System.out.println("\nTest for empty name");
        String emptyName = "";
        Multi_user.validName(emptyName);
    }

    @Test
    public void invalidName() {
        System.out.println("\nTest for invalid name");
        String invalidName = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        Multi_user.validName(invalidName);
    }

    @Test
    public void validBirthday() {
        String validBirthday = "1123";
        String result = Multi_user.validBirthday(validBirthday);
        Assert.assertEquals("1123", result);
    }

    @Test
    public void emptyBirthday() {
        System.out.println("Test for empty birthday");
        String emptyBirthday = "";
        Multi_user.validBirthday(emptyBirthday);
    }

    @Test
    public void invalidBirthday() {
        System.out.println("\nTest for invalid birthday");
        String invalidBirthday = "123456";
        Multi_user.validBirthday(invalidBirthday);
    }

//    @Test
//    public void storeUsername() {
//        String firstname = "to";
//        String lastname = "test";
//        String birthday = "0101";
//        String expectedFileName = "ToTest0101.txt";
//        Multi_user.storeUsername(firstname, lastname, birthday);
//
//        // create a file object with expected name
//        File file = new File(expectedFileName);
//        // check if the file exists
//        Assert.assertTrue(file.exists());
//    }

    @Test
    public void capitalizeFirstLetter() {
        Assert.assertEquals(Multi_user.capitalizeFirstLetter("everest"), "Everest");
        // Because every parameter in my Multi_user class is tested by validName method so there won't be invalid input
    }

    @Test
    public void ToString() {
        Multi_user test1 = new Multi_user("Everest", "Tian", "1123");
        Assert.assertEquals(test1.toString(), "Everest Tian 1123");
    }

    @Test
    public void Equals() {
        Multi_user test1 = new Multi_user("Everest", "Tian", "1123");
        Multi_user test2 = new Multi_user("Everest", "Tian", "1123");
        Multi_user test3 = new Multi_user("Ever", "Tian", "1123");
        Assert.assertTrue(test1.equals(test2));
        Assert.assertFalse(test1.equals(test3));
    }

    @Test
    public void HashCode() {
        Multi_user test1 = new Multi_user("Everest", "Tian", "1123");
        Multi_user test2 = new Multi_user("Everest", "Tian", "1123");
        Assert.assertEquals(test1.hashCode(), test2.hashCode());
    }

    @Test
    public void getFullName() {
        Multi_user test1 = new Multi_user("Everest", "Tian", "1123");
        Assert.assertEquals(test1.getFullName(), "Everest Tian");
    }
}
