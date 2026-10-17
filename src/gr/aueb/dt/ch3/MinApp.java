package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * The MinApp program reads two integers
 * and calculates the minimum of them.
 */
public class MinApp {

    /**
     * The main method starts the program.
     *
     * @param args command-line arguments, which are not used
     */
    public static void main(String[] args) {

        // Creates a Scanner object to read input from the user.
        Scanner scanner = new Scanner(System.in);

        // Asks the user to enter the first integer.
        System.out.print("Enter the first integer: ");
        int firstNumber = scanner.nextInt();

        // Asks the user to enter the second integer.
        System.out.print("Enter the second integer: ");
        int secondNumber = scanner.nextInt();

        // Stores the minimum of the two integers.
        int minimum;

        // Compares the two integers.
        if (firstNumber < secondNumber) {
            minimum = firstNumber;
        } else {
            minimum = secondNumber;
        }

        // Displays the minimum integer.
        System.out.println("The minimum number is: " + minimum);

        // Closes the Scanner.
        scanner.close();
    }
}