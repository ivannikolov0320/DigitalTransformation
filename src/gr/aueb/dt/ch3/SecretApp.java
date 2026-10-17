package gr.aueb.dt.ch3;

import java.util.Random;
import java.util.Scanner;

/**
 * The SecretApp program generates a positive secret integer.
 * The user enters integer numbers until the secret number is guessed.
 */
public class SecretApp {

    /**
     * The main method starts the program.
     *
     * @param args command-line arguments, which are not used
     */
    public static void main(String[] args) {

        // Creates a Scanner object to read input from the user.
        Scanner scanner = new Scanner(System.in);

        // Creates a Random object to generate the secret number.
        Random random = new Random();

        /*
         * Generates a positive random integer.
         *
         * Integer.MAX_VALUE is excluded, so the generated number
         * is between 1 and 2,147,483,646.
         */
        int secretNumber = random.nextInt(Integer.MAX_VALUE - 1) + 1;

        // Stores the number entered by the user.
        int guess = 0;

        // Stores the number of valid attempts.
        int attempts = 0;

        System.out.println("Guess the secret number!");
        System.out.println("The secret number is a positive integer.");

        /*
         * The loop continues until the user guesses
         * the correct secret number.
         */
        while (guess != secretNumber) {

            System.out.print("Enter a positive integer: ");

            // Checks whether the user entered a valid integer.
            if (scanner.hasNextInt()) {

                // Reads the integer entered by the user.
                guess = scanner.nextInt();

                // Checks whether the entered number is positive.
                if (guess <= 0) {
                    System.out.println(
                            "Invalid input. Please enter a positive integer."
                    );
                    continue;
                }

                // Increases the number of valid attempts.
                attempts++;

                // Checks whether the entered number is too low.
                if (guess < secretNumber) {
                    System.out.println("The secret number is higher.");

                    // Checks whether the entered number is too high.
                } else if (guess > secretNumber) {
                    System.out.println("The secret number is lower.");

                    // Runs when the entered number is correct.
                } else {
                    System.out.println(
                            "Correct! You guessed the secret number."
                    );

                    System.out.println(
                            "Number of attempts: " + attempts
                    );
                }

            } else {

                // Displays an error if the input is not an integer.
                System.out.println(
                        "Invalid input. Please enter a positive integer."
                );

                // Removes the invalid value from the Scanner.
                scanner.next();
            }
        }

        // Closes the Scanner when the program ends.
        scanner.close();
    }
}