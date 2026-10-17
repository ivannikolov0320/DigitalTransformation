package gr.aueb.dt.ch3;

import java.util.Scanner;

public class SumApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int i = 1;
        int n = 0;

        System.out.println("Please enter a number (int)");
        n = sc.nextInt();

        while ( i <= n) {
            sum +=i;
            i++;

        }

        System.out.println("The sum is " + sum);
    }
}
