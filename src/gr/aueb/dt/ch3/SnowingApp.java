package gr.aueb.dt.ch3;

import java.util.Scanner;

public class SnowingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int temperature = 0;
        boolean isRaining = false;
        boolean isSnowing = false;

        System.out.println("Please enter whether it is raining");
        isRaining = sc.nextBoolean();

        System.out.println("Please enter the temperature:");
        temperature = sc.nextInt();

        isSnowing = isRaining && (temperature < 0);

        System.out.println("Is snowing? " + isSnowing);

        System.out.println("Is temperature below zero? " + isRaining);
    }
}
