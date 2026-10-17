package gr.aueb.dt.ch3;

import java.util.Random;
import java.util.Scanner;

/**
 * The SecretAppOneTry program generates a positive secret integer.
 * The user has only one attempt to guess the secret number.
 */
public class SecretAppOneTry {

    /**
     * The main method starts the program.
     *
     * @param args command-line arguments, which are not used
     */
    public static void main(String[] args) {

        // Creates a Scanner object to read the user's input.
        Scanner scanner = new Scanner(System.in);

        // Creates a Random object to generate the secret number.
        Random random = new Random();

        // Generates a positive random integer.
        int secretNumber = random.nextInt(Integer.MAX_VALUE - 1) + 1;

        // Asks the user to enter one guess.
        System.out.print("Enter a positive integer: ");

        // Checks whether the entered value is an integer.
        if (scanner.hasNextInt()) {

            // Reads the user's guess.
            int guess = scanner.nextInt();

            // Checks whether the entered integer is positive.
            if (guess <= 0) {
                System.out.println(
                        "Invalid input. Please enter a positive integer."
                );

                // Checks whether the guess is correct.
            } else if (guess == secretNumber) {
                System.out.println(
                        "Correct! You guessed the secret number."
                );

                // Runs when the guess is incorrect.
            } else {
                System.out.println(
                        "Wrong guess. The secret number was: "
                                + secretNumber
                );
            }

        } else {

            // Runs when the entered value is not an integer.
            System.out.println(
                    "Invalid input. Please enter a positive integer."
            );
        }

        // Closes the Scanner because it is no longer needed.
        scanner.close();
    }
}