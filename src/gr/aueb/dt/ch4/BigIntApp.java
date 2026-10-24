package gr.aueb.dt.ch4;

import java.math.BigInteger;
import java.util.Scanner;

public class BigIntApp {

    public static void main(String[] args) {
        Scanner scanner;
        BigInteger base;
        BigInteger result;
        int power;

        scanner = new Scanner(System.in);

        System.out.print("Enter the base: ");
        base = scanner.nextBigInteger();

        System.out.print("Enter the power: ");
        power = scanner.nextInt();

        result = base.pow(power);

        System.out.println(base + "^" + power + " = " + result);

        scanner.close();
    }
}