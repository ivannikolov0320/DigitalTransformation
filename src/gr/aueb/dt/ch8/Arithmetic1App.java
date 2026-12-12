package gr.aueb.dt.ch8;

import java.util.Scanner;

public class Arithmetic1App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        int result = 0;

        try {
            System.out.println("Please enter the two integers: ");

            num1 = scanner.nextInt();
            num2 = scanner.nextInt();
            result = num1 / num2;


            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Division by zero is not allowed");
        }

    }
}
