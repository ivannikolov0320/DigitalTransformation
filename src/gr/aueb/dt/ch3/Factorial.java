package gr.aueb.dt.ch3;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        // Подканва потребителя да въведе начална стойност
        System.out.print("Enter initial value: ");
        int sum = scanner.nextInt();

        // Подканва потребителя да въведе стойността за добавяне
        System.out.print("Enter increment: ");
        int increment = scanner.nextInt();

        // Подканва потребителя да въведе целевата стойност
        System.out.print("Enter target value: ");
        int target = scanner.nextInt();

        // Променлива за броене на извършените добавяния
        int count = 0;

        // Изпълнява цикъла, докато сумата е по-малка от целта
        while (sum < target) {

            // Добавя зададената стойност към текущата сума
            sum += increment;

            // Увеличава брояча на добавянията с 1
            count++;
        }

        // Извежда крайната стойност след приключване на цикъла
        System.out.println("Final value: " + sum);

        // Извежда броя на извършените добавяния
        System.out.println("Additions: " + count);

        // Затваря Scanner обекта
        scanner.close();
    }
}
