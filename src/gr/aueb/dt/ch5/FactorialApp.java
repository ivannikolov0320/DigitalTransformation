package gr.aueb.dt.ch5;

import java.util.Scanner;

public class FactorialApp {

    public static void main(String[] args) {

        // Declare and initialize the variables
        int number = 0;
        long result = 0L;

        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // Read an integer from the user
        System.out.print("Enter a non-negative integer: ");
        number = scanner.nextInt();

        // Check if the entered number is valid
        if (number >= 0) {

            // Call the factorial method and save the result
            result = factorial(number);

            // Display the result
            System.out.println(number + "! = " + result);
        } else {
            System.out.println("Factorial is not defined for negative numbers.");
        }

        // Close the Scanner
        scanner.close();
    }

    // Calculates and returns the factorial of a number
    public static long factorial(int n) {

        // The initial value must be 1 because multiplication by 0 gives 0
        long factorial = 1L;

        // Multiply all integers from 1 to n
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        // Return the calculated factorial
        return factorial;
    }
}
