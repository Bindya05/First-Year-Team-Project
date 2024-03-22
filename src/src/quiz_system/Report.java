package src.quiz_system;

import java.util.Scanner;

/**
 * This is a class to execute the log information to the console
 */
class Report {
    public static void showLog(Scanner scanner) {
        src.quiz_system.Summary summary = new src.quiz_system.Summary();
        summary.printAllUserIdsAndQuizIds();

        //Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a user ID to view their quizzes, or type 'exit' to quit:");
        String userIdInput = scanner.nextLine();
        while (!userIdInput.equalsIgnoreCase("exit")) {
            System.out.println("Enter a quiz ID for detailed review, or 'back' to select another user:");
            String quizIdInput = scanner.nextLine();
            while (!quizIdInput.equalsIgnoreCase("back")) {
                summary.printDetailedReview(userIdInput, quizIdInput);
                System.out.println("Enter another quiz ID for detailed review, or 'back' to select another user:");
                quizIdInput = scanner.nextLine();
            }
            System.out.println("Enter a user ID to view their quizzes, or type 'exit' to quit:");
            userIdInput = scanner.nextLine();
        }
        //scanner.close();
    }
}