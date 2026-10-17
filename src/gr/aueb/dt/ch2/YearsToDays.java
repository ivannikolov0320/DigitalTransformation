package gr.aueb.dt.ch2;

import java.util.Scanner;

/*
* The user inserts their age (assume it is an integer)
* and the program calculates and returns the age in days format.
* Assume that 1 year = 365 days. For Example.
* 20(years) then th output should be 7300 days
 */

public class YearsToDays {

    public static void main(String[] args) {

        int year = 0;
        int days = 0;

    int DAYS_IN_YEAR = 365;
    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter Years: ");

    year = scanner.nextInt();

    days = year * DAYS_IN_YEAR;

    System.out.printf("Years in days is: %d", days);
    }
}
