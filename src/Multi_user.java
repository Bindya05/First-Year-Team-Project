import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Objects;
import java.util.Scanner;

public class Multi_user {
    // create a Scanner object to get user's input
    static Scanner myScanner = new Scanner(System.in);
    private String firstname;
    private String lastname;
    private String birthday;

    // constructor of Multi_user class
    private Multi_user(String firstname, String lastname, String birthday) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthday = birthday;
        storeUsername(this.firstname, this.lastname, this.birthday);
    }


    private static Multi_user getInstance() {

        // create an array save the value of name returned by validName()
        String[] fullName = validName();

        // capitalize the first name and last name and assign them to the variables
        String firstname = capitalizeFirstLetter(fullName[0]);
        String lastname = capitalizeFirstLetter(fullName[1]);
        // assign birthday to a variable
        String birthday = validBirthday();
        // safe to create a Multi_user object
        return new Multi_user(firstname, lastname, birthday);
    }


    private static String[] validName() {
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

                // throw an exception when name input is empty
                if (name.isEmpty()) throw new IllegalArgumentException();

                // Removing all whitespaces at the beginning and the end of the string
                name = name.trim();

                // Get all substrings separated by whitespaces
                elements = name.split("\\s+");

                // The maximum number of part a name contains is 3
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
            } // catch exception when input is empty
            catch (IllegalArgumentException e) {
                System.out.println("The input of username cannot be empty or more than 32 words each part, please type in again.");
            } // catch other exception
            catch (Exception e) {
                System.out.println("Something else went wrong.");
            }

        } while (!validNameInput);
        return elements;
    }

    private static String validBirthday() {
        String dateOfBirth = null;
        boolean validBirthdayInput = false;
        do {
            try {
                // prompt to enter the date of birth with example
                System.out.println("Please enter your date of birth (month and day) \n eg. \"0908\".");

                // get use's input from keyboard
                dateOfBirth = myScanner.nextLine();

                // throw an exception when name input is empty
                if (dateOfBirth.length() != 4) throw new IllegalArgumentException();

                // Removing all whitespaces at the beginning and the end of the string
                dateOfBirth = dateOfBirth.trim();

                validBirthdayInput = true;

                // catch exception when input is empty or invalid
            } catch (IllegalArgumentException e) {
                System.out.println("The input of date of birth cannot be empty and should be 4 digits.");
            } catch (Exception e) {
                System.out.println("Something else went wrong.");
            }

        } while (!validBirthdayInput);
        return dateOfBirth;
    }


    public static void storeUsername(String firstname, String lastname, String birthday) {
        try (PrintWriter writer = new PrintWriter("username.txt")) {
            writer.println(firstname + " " + lastname + " " + birthday);
        } catch (IOException e) {
            System.out.println("Can't store it in username.txt.");
        }
    }

    // method to capitalize the first letter in firstname and lastname
    public static String capitalizeFirstLetter(String str) {
        if (str == null || str.isEmpty()) return null;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    @Override
    public String toString() {
        return firstname + " " + lastname + " " + birthday;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        Multi_user username = (Multi_user) o;
        return Objects.equals(firstname, username.firstname) && Objects.equals(lastname, username.lastname) && Objects.equals(birthday, username.birthday);
    }


}




