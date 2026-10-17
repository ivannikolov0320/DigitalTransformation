package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * The DivisionApp program allows the user to repeatedly
 * enter two integers and divide the numerator by the denominator.
 *
 * The program exits when the numerator is zero.
 * Division by zero is not allowed.
 */
public class DivisionApp {

    /**
     * The main method starts the program.
     *
     * @param args command-line arguments, which are not used
     */
    public static void main(String[] args) {

        // Creates a Scanner object to read input from the user.
        Scanner scanner = new Scanner(System.in);

        // Displays information about the exit condition.
        System.out.println("Integer Division Program");
        System.out.println("Enter 0 as the numerator to exit.");

        /*
         * The loop continues until the user enters
         * zero as the numerator.
         */
        while (true) {

            // Asks the user to enter the numerator.
            System.out.print("\nEnter the numerator: ");

            // Checks whether the input is a valid integer.
            if (!scanner.hasNextInt()) {
                System.out.println(
                        "Invalid input. Please enter an integer."
                );

                // Removes the invalid input from the Scanner.
                scanner.next();
                continue;
            }

            // Reads the numerator.
            int numerator = scanner.nextInt();

            // Checks the exit condition.
            if (numerator == 0) {
                System.out.println("The program has ended.");
                break;
            }

            // Asks the user to enter the denominator.
            System.out.print("Enter the denominator: ");

            // Checks whether the input is a valid integer.
            if (!scanner.hasNextInt()) {
                System.out.println(
                        "Invalid input. Please enter an integer."
                );

                // Removes the invalid input from the Scanner.
                scanner.next();
                continue;
            }

            // Reads the denominator.
            int denominator = scanner.nextInt();

            // Checks whether the denominator is zero.
            if (denominator == 0) {
                System.out.println(
                        "Error: Division by zero is not allowed."
                );
                continue;
            }

            /*
             * Converts the numerator to double before division
             * so that the result can contain decimal places.
             */
            double result = (double) numerator / denominator;

            // Displays the result of the division.
            System.out.println(
                    numerator + " / " + denominator + " = " + result
            );
        }

        // Closes the Scanner when the program finishes.
        scanner.close();
    }
}