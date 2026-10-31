package gr.aueb.dt.ch5;

import java.util.Scanner;

public class AddApp {

    public static void main(String[] args) {

        // Declare and initialize all variables
        int firstNumber = 0;
        int secondNumber = 0;
        int sum = 0;
        int difference = 0;
        double quotient = 0.0;

        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // Read the first integer
        System.out.print("Enter the first integer: ");
        firstNumber = scanner.nextInt();

        // Read the second integer
        System.out.print("Enter the second integer: ");
        secondNumber = scanner.nextInt();

        // Call the add method and save the result
        sum = add(firstNumber, secondNumber);

        // Call the sub method and save the result
        difference = sub(firstNumber, secondNumber);

        // Display the results from add and sub
        System.out.println("Addition result: " + sum);
        System.out.println("Subtraction result: " + difference);

        // Check if the second number is not zero
        if (secondNumber != 0) {

            // Call the div method and save the result
            quotient = div(firstNumber, secondNumber);

            // Display the division result
            System.out.println("Division result: " + quotient);
        } else {
            System.out.println("Division by zero is not allowed.");
        }

        // Close the Scanner
        scanner.close();
    }

    // Returns the sum of two integers
    public static int add(int a, int b) {
        return a + b;
    }

    // Returns the difference between two integers
    public static int sub(int a, int b) {
        return a - b;
    }

    // Returns the result of the division
    public static double div(int a, int b) {
        return (double) a / b;
    }
}