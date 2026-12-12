package gr.aueb.dt.ch7;

import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {

        // Declare and initialize the variables
        String text = "";
        boolean result = false;

        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // Read a string from the user
        System.out.print("Enter a string: ");
        text = scanner.nextLine();

        // Call the method and store the result
        result = isPalindrome(text);

        // Display the result
        if (result) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }

        // Close the Scanner
        scanner.close();
    }

    /**
     * Checks if a string is a palindrome.
     *
     * @param s the string to check
     * @return true if the string is a palindrome, otherwise false
     */
    public static boolean isPalindrome(String s) {

        // Compare characters from the beginning and the end
        for (int i = 0; i < s.length() / 2; i++) {

            // Check if the corresponding characters are different
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                return false;
            }
        }

        // Return true if all corresponding characters match
        return true;
    }
}
