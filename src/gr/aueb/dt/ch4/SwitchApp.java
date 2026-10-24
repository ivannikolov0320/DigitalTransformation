package gr.aueb.dt.ch4;

import java.util.Scanner;

public class SwitchApp {

    public static void main(String[] args) {
        Scanner scanner;
        int choice;

        scanner = new Scanner(System.in);

        System.out.println("Please select an option:");
        System.out.println("1. Insert");
        System.out.println("2. Update");
        System.out.println("3. Delete");
        System.out.println("4. Search");
        System.out.println("5. Exit");
        System.out.print("Your choice: ");

        choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println("You selected Insert.");
                break;
            case 2:
                System.out.println("You selected Update.");
                break;
            case 3:
                System.out.println("You selected Delete.");
                break;
            case 4:
                System.out.println("You selected Search.");
                break;
            case 5:
                System.out.println("You selected Exit.");
                break;
            default:
                System.out.println("Invalid option. Please select from 1 to 5.");
                break;
        }

        scanner.close();
    }
}