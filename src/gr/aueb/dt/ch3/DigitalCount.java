package gr.aueb.dt.ch3;

// Imports the Scanner class to read input from the user.
import java.util.Scanner;

/**
 * The DigitalCount program counts the number of digits
 * in an integer provided by the user.
 */
public class DigitalCount {

    /**
     * The main method is the starting point of the program.
     *
     * @param args command-line arguments, which are not used
     */
    public static void main(String[] args) {

        // Creates a Scanner object to read input from the keyboard.
        Scanner scanner = new Scanner(System.in);

        // Asks the user to enter an integer.
        System.out.print("Enter an integer: ");

        // Checks whether the entered value is a valid integer.
        if (scanner.hasNextInt()) {

            // Reads and stores the integer.
            int number = scanner.nextInt();

            // Calls the countDigits method and stores the result.
            int result = countDigits(number);

            // Displays the result.
            System.out.println("The number of digits is: " + result);

        } else {

            // Displays an error message if the input is not an integer.
            System.out.println("Invalid input. Please enter a valid integer.");
        }

        // Closes the Scanner after it is no longer needed.
        scanner.close();
    }

    /**
     * Counts the number of digits in an integer.
     * The negative sign is not counted as a digit.
     *
     * @param number the integer whose digits will be counted
     * @return the number of digits in the integer
     */
    public static int countDigits(int number) {

        // Zero is a special case because it contains one digit.
        if (number == 0) {
            return 1;
        }

        // Stores the number of digits.
        int digitCount = 0;

        /*
         * Each division by 10 removes the last digit.
         * The loop continues until the number becomes zero.
         */
        while (number != 0) {

            // Removes the last digit.
            number = number / 10;

            // Increases the digit count by one.
            digitCount++;
        }

        // Returns the total number of digits.
        return digitCount;
    }
}