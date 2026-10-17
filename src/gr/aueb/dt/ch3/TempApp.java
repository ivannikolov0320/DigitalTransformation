package gr.aueb.dt.ch3;

import java.util.Scanner;

public class TempApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int temperature = 0;
        boolean isTemperatureBelowZero = false;


        System.out.println("Please enter the temperature in Celsius: ");
        temperature = scanner.nextInt();

        isTemperatureBelowZero = temperature < 0;

        System.out.println("The temperature is " + temperature);
    }
}
