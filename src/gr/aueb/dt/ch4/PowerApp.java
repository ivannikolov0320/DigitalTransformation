package gr.aueb.dt.ch4;

import java.util.Scanner;

public class PowerApp {

    public static void main(String[] args) {
        // Variable declarations
        Scanner scanner;
        int base;
        int power;
        int result;
        int i;

        // Initialization and input
        scanner = new Scanner(System.in);

        System.out.print("Enter the base: ");
        base = scanner.nextInt();

        System.out.print("Enter the power: ");
        power = scanner.nextInt();

        // Calculate base^power
        result = 1;

        for (i = 0; i < power; i++) {
            result = result * base;
        }

        // Print the result
        System.out.println(base + "^" + power + " = " + result);

        scanner.close();
    }
}