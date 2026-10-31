package gr.aueb.dt.ch5;

import java.util.Scanner;

public class PowerApp {

    public static void main(String[] args) {
        int base = 0;
        int exponent = 0;
        int result = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the base: ");
        base = scanner.nextInt();

        System.out.print("Enter a non-negative exponent: ");
        exponent = scanner.nextInt();

        if (exponent >= 0) {
            result = power(base, exponent);
            System.out.println(base + "^" + exponent + " = " + result);
        } else {
            System.out.println("The exponent must be non-negative.");
        }
        scanner.close();
    }

    public static int power(int base, int exponent) {
        int result = 1;
        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }
        return result;
    }
}
