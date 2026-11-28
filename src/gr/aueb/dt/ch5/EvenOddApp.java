package gr.aueb.dt.ch5;

import java.util.Scanner;

public class EvenOddApp {

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static boolean isOdd(int number) {
        return number % 2 != 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        boolean even = false;

        System.out.print("Please enter an integer: ");
        number = scanner.nextInt();

        even = isEven(number);

        if (even) {
            System.out.println("This integer is Even");
        } else {
            System.out.println("This integer is Odd");
        }

        scanner.close();
    }
}