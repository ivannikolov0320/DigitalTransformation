package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * The GradesApp program calculates the average grade
 * based on the sum of grades and the number of modules.
 *
 * Valid grades are between 0 and 10.
 */
public class GradesApp {

    /**
     * The main method starts the program.
     *
     * @param args command-line arguments, which are not used
     */
    public static void main(String[] args) {

        // Creates a Scanner object to read user input.
        Scanner scanner = new Scanner(System.in);

        // Asks the user to enter the sum of all grades.
        System.out.print("Enter the sum of grades: ");
        int sumOfGrades = scanner.nextInt();

        // Asks the user to enter the number of modules.
        System.out.print("Enter the number of modules: ");
        int moduleCount = scanner.nextInt();

        /*
         * The number of modules must be greater than zero.
         * Division by zero is not allowed.
         */
        if (moduleCount <= 0) {
            System.out.println(
                    "Invalid input. The number of modules must be positive."
            );

            /*
             * The minimum possible sum is 0.
             * The maximum possible sum is the number of modules multiplied by 10.
             *
             * For example, if there are 5 modules, the valid sum
             * must be between 0 and 50.
             */
        } else if (sumOfGrades < 0 || sumOfGrades > moduleCount * 10) {
            System.out.println(
                    "Invalid input. Grades must be between 0 and 10."
            );

        } else {

            /*
             * Calculates the average grade.
             * Both values are integers, so the result is also an integer.
             */
            int average = sumOfGrades / moduleCount;

            // Displays the calculated average.
            System.out.println("Average grade: " + average);

            // Determines the feedback based on the average grade.
            if (average >= 9) {
                System.out.println("Excellent");

            } else if (average >= 7) {
                System.out.println("Very good");

            } else if (average >= 5) {
                System.out.println("Good");

            } else {
                System.out.println("Fail");
            }
        }

        // Closes the Scanner because it is no longer needed.
        scanner.close();
    }
}