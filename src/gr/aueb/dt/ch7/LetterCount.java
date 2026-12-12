package gr.aueb.dt.ch7;

import java.util.Scanner;

public class LetterCount {

    public static void main(String[] args) {

        // Declare and initialize the variables
        String s = "";
        char letter = ' ';
        int count = 0;

        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // Read the string
        System.out.print("Enter a string: ");
        s = scanner.nextLine();

        // Read the letter
        System.out.print("Enter a letter: ");
        letter = scanner.next().charAt(0);

        // Call the method
        count = getLetterCount(s, letter);

        // Display the result
        System.out.println("Letter count: " + count);

        // Close the Scanner
        scanner.close();
    }

    /**
     * Counts the occurrences of a specific letter in a string.
     *
     * @param s the string to search
     * @param letter the letter to count
     * @return the number of occurrences
     */
    public static int getLetterCount(String s, char letter) {

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == letter) {
                count++;
            }
        }

        return count;
    }
}