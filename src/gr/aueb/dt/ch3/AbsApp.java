package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * The AbsApp program reads an integer
 * and calculates its absolute value.
 */
public class AbsApp {

    /**
     * The main method starts the program.
     *
     * @param args command-line arguments, which are not used
     */
    public static void main(String[] args) {

        // Creates a Scanner object to read input from the user.
        Scanner scanner = new Scanner(System.in);

        // Asks the user to enter an integer.
        System.out.print("Enter an integer: ");

        // Reads the integer entered by the user.
        int number = scanner.nextInt();

        // Stores the absolute value of the integer.
        int absoluteValue;

        /*
         * If the number is negative, it is multiplied by -1.
         * Otherwise, its value remains unchanged.
         */
        if (number < 0) {
            absoluteValue = -number;
        } else {
            absoluteValue = number;
        }

        // Displays the absolute value.
        System.out.println(
                "The absolute value is: " + absoluteValue
        );

        // Closes the Scanner.
        scanner.close();
    }
}