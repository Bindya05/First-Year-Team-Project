import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Objects;
import java.util.Scanner;

public class Multi_user implements Serializable {

    static Scanner myScanner = new Scanner(System.in);
    private String firstname;
    private String lastname;
    private String birthday;

    public static void main(String[] args) {
        System.out.println("Please enter your name and date of birth (month and day) with space. eg. \"Everest Tian 1123\"");
        String username = myScanner.nextLine();
        getInstance(username);
    }

    // constructor
    private Multi_user(String firstname, String lastname, String birthday) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthday = birthday;
        storeUsername(this.firstname, this.lastname, this.birthday);
    }

    private static boolean isValidString(String name) {
        if (name == null) return false;

        /* Checking whether each character is in the "A-Z" or "a-z" range,
           and return false immediately as soon as the first character
           out of this range is detected. */
        for (char c : name.toCharArray()) {
            if (!(((c >= 65) && (c <= 90)) || ((c >= 97) && (c <= 122)))) {
                return false;
            }
        }
        return true;
    }

    //
    public static Multi_user getInstance(String username) {
        // Nothing in - leave right away
        if (username == null) return null;

        // Removing all whitespaces at the beginning and the end of the string
        username = username.trim();

        // Get all substrings separated by whitespaces
        String[] elements = username.split("\\s+");

        if (elements.length != 3) return null;

        // Both firstname and lastname must be valid strings,
        // and each of them must contain fewer than 32 characters
        if (!isValidString(elements[0]) || !isValidString(elements[1]) ||
                elements[0].length() > 32 || elements[1].length() > 32 || elements[2].length() > 4)
            return null;

        // Finally, safe to create a Multi_user object
        return new Multi_user(capitalizeFirstLetter(elements[0]), capitalizeFirstLetter(elements[1]), elements[2]);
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
        return firstname + "" + lastname + "" + birthday;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        Multi_user username = (Multi_user) o;
        return Objects.equals(firstname, username.firstname) && Objects.equals(lastname, username.lastname) && Objects.equals(birthday, username.birthday);
    }


}



