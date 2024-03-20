package quiz_system;

import java.io.*;
import java.util.*;

/**
 * This class represents multi-user. It has methods relating to save username which consists of full name and date of birth(month and day). I also added some methods with the same name but needing parameter for testing.
 *
 * @author Everest Tian(Yueran Tian)
 */
public class Multi_user {
    // create a Scanner object to get user's input
    static Scanner myScanner = new Scanner(System.in);
    private String[] user;
    private String firstname;
    private String lastname;
    private String birthday;
    private String fileName;
    private File file;
    private List<Question> questions;
    private List<Question> newQuestions;

    /**
     * This is a constructor for the multi_user object containing the fields first name, last name and birthday
     */
    // constructor of Multi_user class
    public Multi_user(String firstname, String lastname, String birthday) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthday = birthday;
        this.newQuestions = new ArrayList<>();
        this.fileName = firstname + lastname + birthday +".txt";
        // Creates a unique user file to store questions in
        this.file = new File(fileName);
        // Checks if the file exists
        if (file.exists()) {
            // If the file exists we load questions from the file
            this.questions=loadIncorrectQuestions();
        } else {
            // If not we create a new file and make an empty array for the questions
            try {
                file.createNewFile();// Create a new file if it doesn't exist
                this.questions = new ArrayList<>();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * This method gets valid information by calling other relating methods to process users' input
     * @return A String of all the users information, this is used when constructing the object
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

        /*return new String[]{firstname,lastname,birthday};

         */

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
     * This is a method taking name as a parameter to be used for testing specifically
     * @param name represents the full name of user
     * @return a string array comprised of first name and last name.
     */
    public static String[] validName(String name) {
        // initialize the array
        String[] elements = new String[2];

        try {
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
        } // catch exception when input is invalid
        catch (IllegalArgumentException e) {
            System.out.println("The input of username cannot be empty and should be less than 20 words each part, please type in again.");
        } // catch other exception
        catch (Exception e) {
            System.out.println("Something else went wrong.");
        }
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
     * This is a method taking birthday as a parameter to be used for testing specifically
     * @param dateOfBirth represents the birthday(month and day) of user
     * @return a string of date of birth(month and day)
     */
    // method to check if birth of date is valid
    public static String validBirthday(String dateOfBirth) {
            try {
                // Removing all whitespaces at the beginning and the end of the string
                dateOfBirth = dateOfBirth.trim();

                // throw an exception when birthday input is not 4 digits
                if (dateOfBirth.length() != 4) throw new IllegalArgumentException();

            } // catch exception when input is invalid
            catch (IllegalArgumentException e) {
                System.out.println("The input of date of birth cannot be empty and should be 4 digits.");
            } // catch other exception
            catch (Exception e) {
                System.out.println("Something else went wrong.");
            }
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
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("{}");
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
     * Adds a question to the list of the users incorrect questions
     * @param question The question object being added to the questions array
     * @author Indya Ware
     */
    public void addQuestion(Question question) {
        // checks if the question is already in the list of questions loaded from the users file
        if (!newQuestions.contains(question)) {
            // If not it is added to the array of question objects
            newQuestions.add(question);
        }
    }


    /**
     * This method is used to save the questions that the user got incorrect to the users text file, so they can be
     * retrieved for the revision part of the project using loadIncorrectQuestions method
     * @author Indya Ware
     */
    public void saveIncorrectQuestions() {
        // Opens a new writer to write to the file
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            // Loops through every question in the array of question objects
            for (Question question : newQuestions) {
                // Writes out all the fields of the question object to file line byb line
                writer.println(question.getQuestionText());
                writer.println(question.getOptions().toString());
                writer.println(question.getCorrectAnswers().toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * A method that loads all the user questions that they have got wrong from their designated file and stores them
     * in an array of question objects so that they can be used in the revision part of the project.
     * @return A list of Question objects loaded from the users file
     * @author Indya Ware
     */
    public List<Question> loadIncorrectQuestions() {
        // Creates a new array to hold the questions that are loaded from the file.
        List<Question> loadedQuestions = new ArrayList<>();
        // Creates a new reader to be able to read the text file
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            // Loops through every line of the file until it reaches an empty line
            while ((line = reader.readLine()) != null) {
                // gets all the information for each question and saves it to a variable
                String questionText = line;
                String optionsString = reader.readLine();
                String correctAnswersString = reader.readLine();

                // Makes the options and correct answers int a list of strings to fit the format required by the class
                List<String> options = Arrays.asList(optionsString.substring
                        (1, optionsString.length() - 1).split(", "));
                List<String> correctAnswers = Arrays.asList(correctAnswersString.substring
                        (1, correctAnswersString.length() - 1).split(", "));

                // Create a question object from the retrieved data
                Question question = new Question(questionText, options, correctAnswers);
                // Add the new question object to the list of loaded questions
                loadedQuestions.add(question);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        // Returns the list of questions to the user
        return loadedQuestions;
    }

    /**
     * Returns the full name of the user, used in revision and quiz classes
     * @return Full name of the user
     * @author Indya Ware
     */
    public String getFullName() {
        return firstname + " " + lastname;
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




