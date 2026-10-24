package gr.aueb.dt.ch4;

import java.util.Scanner;

public class SwitchExpression {

    public static void main(String[] args) {
        Scanner scanner;
        int grade;
        String classification;

        scanner = new Scanner(System.in);

        System.out.print("Enter a grade from 1 to 10: ");
        grade = scanner.nextInt();

        classification = switch (grade) {
            case 1, 2, 3, 4 -> "F";
            case 5, 6 -> "C";
            case 7, 8 -> "B";
            case 9, 10 -> "A";
            default -> "U";
        };

        System.out.println(classification);

        scanner.close();
    }
}