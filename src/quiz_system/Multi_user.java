package quiz_system;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Scanner;

/**
 * This class represents multi-user. It has methods relating to save username which consists of full name and date of birth(money and day).
 *
 * @author Everest Tian(Yueran Tian)
 */
public class Multi_user {
    // create a Scanner object to get user's input
    static Scanner myScanner = new Scanner(System.in);
    private String firstname;
    private String lastname;
    private String birthday;

    /**
     * This constructor sets all the internal fields
     * @param firstname represents the first name of user
     * @param lastname represents the last name of user
     * @param birthday represents the date of birth(month and day).
     */
    // constructor of Multi_user class
    public Multi_user(String firstname, String lastname, String birthday) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthday = birthday;
        storeUsername(this.firstname, this.lastname, this.birthday);
    }

    /**
     * This method gets valid information by calling other relating methods to process users' input
     * @return valid data to constructor to create instance of this class
     */
    // method to create Multi_user instances
    public static Multi_user getInstance() {

        // create an array save the value of name returned by validName()
        String[] fullName = validName();

        // capitalize the first letter in first name and last name and assign them to the variables
        String firstname = capitalizeFirstLetter(fullName[0]);
        String lastname = capitalizeFirstLetter(fullName[1]);
        // assign birthday to a variable
        String birthday = validBirthday();
        // safe to create a Multi_user object
        return new Multi_user(firstname, lastname, birthday);
    }

    /**
     * This method checks if the name input is valid and splits it into elements in an array.
     * The name should be two parts, first name and last name and when given invalid or empty input,
     * it will prompt user to input again.
     *
     * @return a string array comprised of first name and last name.
     */
    // method to get user's input and check if valid
    public static String[] validName() {
        // initialize the array
        String[] elements = new String[2];
        // variable to store whether name is invalid
        boolean validNameInput = false;
        // continue entering when name is invalid
        do {
            try {
                // prompt to enter the name with example
                System.out.println("Please enter your name with space. \n eg. \"Everest Tian\"");

                // get use's input from keyboard
                String name = myScanner.nextLine();

                // Removing all whitespaces at the beginning and the end of the string
                name = name.trim();

                // Get all substrings separated by whitespaces
                elements = name.split("\\s+");

                // A name should have two substrings
                if (elements.length != 2) throw new IllegalArgumentException();

                // iterate every part of the name
                for (String word : elements) {

                    // every word of name should contain no more than 20 words
                    if (word.length() >= 20) throw new IllegalArgumentException();

                    // iterate every character in name
                    for (int i = 0; i < word.length(); i++) {
                        char c = word.charAt(i);

                        /* Checking whether each character is in the "A-Z" or "a-z" range,
                           and return false immediately as soon as the first character
                           out of this range is detected. */
                        if (!(((c >= 65) && (c <= 90)) || ((c >= 97) && (c <= 122))))
                            throw new IllegalArgumentException();
                    }
                }
                validNameInput = true;
            } // catch exception when input is invalid
            catch (IllegalArgumentException e) {
                System.out.println("The input of username shouldn't be more than 32 words each part or empty, please type in again.");
            } // catch exception when input is empty
            catch (NoSuchElementException e) {
                System.out.println("The input of username shouldn't be more than 32 words each part or empty, please type in again.");
            } // catch other exception
            catch (Exception e) {
                System.out.println("Something else went wrong.");
            }

        } while (!validNameInput);

        // return an array in which first element is first name and second one is last name
        return elements;
    }

    /**
     * This method checks whether the birthday input is valid and not empty.
     *
     * @return a string of date of birth(month and day)
     */
    // method to check if birth of date is valid
    public static String validBirthday() {
        // variable to store whether data of birth is invalid
        String dateOfBirth = "";
        boolean validBirthdayInput = false;
        // continue entering when birthday is invalid
        do {
            try {
                // prompt to enter the date of birth with example
                System.out.println("Please enter your date of birth (month and day) \n eg. \"0908\".");

                // get use's input from keyboard
                dateOfBirth = myScanner.nextLine();

                // Removing all whitespaces at the beginning and the end of the string
                dateOfBirth = dateOfBirth.trim();

                // throw an exception when birthday input is not 4 digits
                if (dateOfBirth.length() != 4) throw new IllegalArgumentException();

                validBirthdayInput = true;

            } // catch exception when input is invalid
            catch (IllegalArgumentException e) {
                System.out.println("The input of date of birth cannot be empty and should be 4 digits.");
            } // catch exception when input is empty
            catch (NoSuchElementException e) {
                System.out.println("The input of date of birth cannot be empty and should be 4 digits.");
            } // catch other exception
            catch (Exception e) {
                System.out.println("Something else went wrong.");
            }

        } while (!validBirthdayInput);
        return dateOfBirth;
    }

    /**
     * This method creates a file whose name is username when creating instance objects.
     * @param firstname represents the first name of user
     * @param lastname represents the last name of user
     * @param birthday represents the date of birth(month and day)
     */
    // method to save the inputs of name and birthday to a file whose name is username
    public static void storeUsername(String firstname, String lastname, String birthday) {
        String fileName = firstname + lastname + birthday + ".txt";

        // write the username to the file
        try (PrintWriter writer = new PrintWriter(fileName)) {
            writer.println(firstname + " " + lastname + " " + birthday);
        } catch (IOException e) {
            System.out.println("Can't store it in " + fileName);
        }
    }

    /**
     * This method is used to capitalize the first letter
     * @param str represents the words whose first letter needs to be capitalized
     * @return the string with first letter capitalized
     */
    // method to capitalize the first letter in firstname and lastname
    public static String capitalizeFirstLetter(String str) {
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    /**
     * This method overrides the toString method with the human-readable version of an instance object
     * @return the human-readable information of users
     */
    @Override
    public String toString() {
        return firstname + " " + lastname + " " + birthday;
    }

    /**
     * This method overrides the equal method when using "=="
     * @param o represents the object to compare
     * @return whether two objects are the same
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        Multi_user username = (Multi_user) o;
        return Objects.equals(firstname, username.firstname) && Objects.equals(lastname, username.lastname) && Objects.equals(birthday, username.birthday);
    }

    /**
     * This method overrides the hashCode method
     * @return the hash code depending on three attributes
     */
    @Override
    public int hashCode() {
        return Objects.hash(firstname, lastname, birthday);
    }

    public static void main(String[] args) {
        getInstance();
    }
}




