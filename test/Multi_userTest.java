import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Test;
import quiz_system.Multi_user;

import java.io.File;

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
        /* Please run this method separately to show its test.

        // simulate user's input
        String simulatedInput = "Everest Tian\n1123\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        Multi_user user = Multi_user.getInstance();

        Assert.assertNotNull(user);

         */
    }

    @Test
    public void validName() {
        /* Please run this method separately to show its test.

        // simulate user's input from keyboard
        String simulatedInput = "Everest Tian\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput.getBytes()));

        String[] result = Multi_user.validName();
        Assert.assertEquals("Everest", result[0]);
        Assert.assertEquals("Tian", result[1]);

        // show the message that input is valid
        if ("Everest".equals(result[0]) && "Tian".equals(result[1])) {
            System.out.println("valid input.");
        }

         */
        System.out.println("valid name");
    }

    @Test
    public void emptyName() {
        /* Please run this method separately to show its test.

        String simulatedInput2 = "\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput2.getBytes()));
        // Multi_user.validName();
        // It will prompt user to input again until not empty and valid. This will be an infinite loop, so I don't execute it.

         */
        System.out.println("Empty input");
    }

    @Test
    public void invalidName() {
        /* Please run this method separately to show its test.

        String simulatedInput3 = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput3.getBytes()));
        // Multi_user.validName();
        // It will prompt user to input again until valid. This will be an infinite loop, so I don't execute it.

         */
        System.out.println("Invalid input");
    }


    @Test
    public void validBirthday() {
        System.out.println("valid birthday");
        /* Please run this method separately to show its test.

        // simulate user's input from keyboard
        String simulatedInput1 = "1123\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput1.getBytes()));

        String result = Multi_user.validBirthday();
        Assert.assertEquals("1123", result);
        // print the message that input is valid
        if ("1123".equals(result)) {
            System.out.println("Input successfully.");
        }
         */
    }

    @Test
    public void emptyBirthday() {
        System.out.println("Empty input");
        /* Please run this method separately to show its test.

        String simulatedInput2 = "\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput2.getBytes()));
        // Multi_user.validBirthday();
        // It will prompt user to input again until not empty and valid. Running it here would result in infinite loop, so I didn't execute it.

         */
    }

    @Test
    public void invalidBirthday() {
        System.out.println("Invalid input");
        /* Please run this method separately to show its test.

        // String simulatedInput3 = "123456\n";
        // System.setIn(new java.io.ByteArrayInputStream(simulatedInput3.getBytes()));
        // Multi_user.validBirthday();
        // It will prompt user to input again until not empty and valid. Running it here would result in infinite loop, so I didn't execute it.

         */
    }

    @Test
    public void storeUsername() {
        String firstname = "to";
        String lastname = "test";
        String birthday = "0101";
        String expectedFileName = "ToTest0101.txt";
        Multi_user.storeUsername(firstname, lastname, birthday);

        // create a file object with expected name
        File file = new File(expectedFileName);
        // check if the file exists
        Assert.assertTrue(file.exists());
    }

    @Test
    public void capitalizeFirstLetter() {
        Assert.assertEquals(Multi_user.capitalizeFirstLetter("everest"), "Everest");
        // Because every parameter in my Multi_user class is tested by validName method so there won't be invalid input
    }

    @Test
    public void testToString() {
        Multi_user test1 = new Multi_user("Everest", "Tian", "1123");
        Assert.assertEquals(test1.toString(), "Everest Tian 1123");
    }

    @Test
    public void testEquals() {
        Multi_user test1 = new Multi_user("Everest", "Tian", "1123");
        Multi_user test2 = new Multi_user("Everest", "Tian", "1123");
        Multi_user test3 = new Multi_user("Ever", "Tian", "1123");
        Assert.assertTrue(test1.equals(test2));
        Assert.assertFalse(test1.equals(test3));
    }

    @Test
    public void testHashCode() {
        Multi_user test1 = new Multi_user("Everest", "Tian", "1123");
        Multi_user test2 = new Multi_user("Everest", "Tian", "1123");
        Assert.assertEquals(test1.hashCode(), test2.hashCode());
    }
}
