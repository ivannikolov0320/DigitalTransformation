package gr.aueb.dt.ch3;

import java.util.Scanner;

public class PowerApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;
        int i = 1;

        System.out.println("Please enter base and power");
        base = sc.nextInt();
        power = sc.nextInt();

        while (i <= power) {
            result *=base;
            i++;
        }
        System.out.println("The result is:" + result);
    }
}
