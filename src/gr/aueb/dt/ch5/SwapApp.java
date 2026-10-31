package gr.aueb.dt.ch5;

import java.util.Scanner;

public class SwapApp {

    public static void main(String[] args) {

        // Declare and initialize the variables
        int firstNumber = 0;
        int secondNumber = 0;

        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // Read the first integer
        System.out.print("Enter the first integer: ");
        firstNumber = scanner.nextInt();

        // Read the second integer
        System.out.print("Enter the second integer: ");
        secondNumber = scanner.nextInt();

        // Display the original values
        System.out.println("Before swapping:");
        System.out.println("First number: " + firstNumber);
        System.out.println("Second number: " + secondNumber);

        // Call the swap method
        swap(firstNumber, secondNumber);

        // Close the Scanner
        scanner.close();
    }

    // Swaps and displays the two values
    public static void swap(int a, int b) {

        // Declare and initialize a temporary variable
        int temp = 0;

        // Swap the values
        temp = a;
        a = b;
        b = temp;

        // Display the swapped values
        System.out.println("After swapping:");
        System.out.println("First number: " + a);
        System.out.println("Second number: " + b);
    }
}