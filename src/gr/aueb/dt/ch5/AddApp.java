package gr.aueb.dt.ch5;

import java.util.Scanner;

public class AddApp {

    public static void main(String[] args) {

        // Създава Scanner за въвеждане на данни от клавиатурата
        Scanner scanner = new Scanner(System.in);

        // Въвеждане на първото цяло число
        System.out.print("Enter the first integer: ");
        int firstNumber = scanner.nextInt();

        // Въвеждане на второто цяло число
        System.out.print("Enter the second integer: ");
        int secondNumber = scanner.nextInt();

        // Извиква метода add() и записва върнатия резултат
        int result = add(firstNumber, secondNumber);

        // Извежда сбора на двете числа
        System.out.println("The sum is: " + result);

        // Затваря Scanner обекта
        scanner.close();
    }

    // Метод, който приема две цели числа
    // и връща техния сбор
    public static int add(int a, int b) {

        // Изчислява сбора
        int sum = a + b;

        // Връща резултата към main метода
        return sum;
    }
}
