package gr.aueb.dt.ch5;

import java.util.Scanner;

public class FactorialApp {

    public static void main(String[] args) {
        int number = 0;
        long result = 0L;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        number = scanner.nextInt();

        if (number >= 0) {
            result = factorial(number);
            System.out.println(number + "! = " + result);
        } else {
            System.out.println("Factorial is not defined for negative numbers.");
        }
        scanner.close();
    }

    public static long factorial(int n) {
        long factorial = 1L;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }
}
