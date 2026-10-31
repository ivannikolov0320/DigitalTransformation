package gr.aueb.dt.ch5;

import java.util.Scanner;

public class RightTriangle {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner scanner = new Scanner(System.in);

        // Read the three sides of the triangle
        System.out.print("Enter side a: ");
        double a = scanner.nextDouble();

        System.out.print("Enter side b: ");
        double b = scanner.nextDouble();

        System.out.print("Enter side c: ");
        double c = scanner.nextDouble();

        // Tolerance for comparing floating-point numbers
        double epsilon = 0.0001;

        // Check if the triangle is right
        boolean isRight =
                Math.abs(a * a + b * b - c * c) < epsilon ||
                        Math.abs(a * a + c * c - b * b) < epsilon ||
                        Math.abs(b * b + c * c - a * a) < epsilon;

        // Display result
        if (isRight) {
            System.out.println("The triangle is right.");
        } else {
            System.out.println("The triangle is not right.");
        }

        // Close Scanner
        scanner.close();
    }
}