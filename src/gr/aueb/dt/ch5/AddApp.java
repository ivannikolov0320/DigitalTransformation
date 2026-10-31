package gr.aueb.dt.ch5;

import java.util.Scanner;

public class AddApp {

    public static void main(String[] args) {

        // Declare and initialize the variables
        int firstNumber = 0;
        int secondNumber = 0;
        int result = 0;

        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // Read the first integer
        System.out.print("Enter the first integer: ");
        firstNumber = scanner.nextInt();

        // Read the second integer
        System.out.print("Enter the second integer: ");
        secondNumber = scanner.nextInt();

        // Call the add method and store the returned value
        result = add(firstNumber, secondNumber);

        // Display the result
        System.out.println("The sum is: " + result);

        // Close the Scanner
        scanner.close();
    }

    // Method that receives two integers and returns their sum
    public static int add(int a, int b) {
        return a + b;
    }
}