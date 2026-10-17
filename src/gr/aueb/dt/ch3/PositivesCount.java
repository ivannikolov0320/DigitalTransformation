package gr.aueb.dt.ch3;

import java.util.Scanner;

public class PositivesCount {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = 0;
        int positivesCount = 0;

        System.out.println("Please enter a positive number(negative for exit)");
        num =  sc.nextInt();

        while ( num >= 0 ){
            positivesCount++;
            System.out.println("Please enter a positive number(negative for exit)");
            num = sc.nextInt();
        }

        System.out.println("Number of positives: " + positivesCount);
    }
}
