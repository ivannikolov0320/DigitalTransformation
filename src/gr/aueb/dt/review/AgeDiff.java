package gr.aueb.dt.review;

import java.util.Scanner;

public class AgeDiff {

    public static void main(String[] args) {

        // Declare and initialize the variables
        int[] ages = {25, 30, 45, 20, 60, 35};
        int age = 0;
        int difference = 0;

        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // Read the age of a specific person
        System.out.print("Enter the person's age: ");
        age = scanner.nextInt();

        // Call the method and store the result
        difference = getAgeDiff(ages, age);

        // Display the result
        System.out.println("Age difference: " + difference);

        // Close the Scanner
        scanner.close();
    }

    /**
     * Calculates the difference between the maximum age
     * in the array and the age of a specific person.
     *
     * @param ages the array containing the ages
     * @param age the age of a specific person
     * @return the difference between the maximum age and the person's age
     */
    public static int getAgeDiff(int[] ages, int age) {

        // Initialize the maximum age with the first element
        int maxAge = ages[0];

        // Traverse the array to find the maximum age
        for (int i = 1; i < ages.length; i++) {

            // Check if the current age is greater than the maximum
            if (ages[i] > maxAge) {
                maxAge = ages[i];
            }
        }

        // Return the difference
        return maxAge - age;
    }
}