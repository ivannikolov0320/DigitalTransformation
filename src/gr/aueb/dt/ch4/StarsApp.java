package gr.aueb.dt.ch4;

public class StarsApp {

    public static void main(String[] args) {
        int i;
        int j;

        // 1. Print ten horizontal stars
        System.out.println("Ten horizontal stars:");

        for (i = 1; i <= 10; i++) {
            System.out.print("*");
        }

        System.out.println();
        System.out.println();

        // 2. Print ten vertical stars
        System.out.println("Ten vertical stars:");

        for (i = 1; i <= 10; i++) {
            System.out.println("*");
        }

        System.out.println();

        // 3. Print 10 rows with 10 stars in each row
        System.out.println("10 rows with 10 stars:");

        for (i = 1; i <= 10; i++) {
            for (j = 1; j <= 10; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();

        // 4. Print stars in increasing order
        System.out.println("Stars in increasing order:");

        for (i = 1; i <= 10; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();

        // 5. Print stars in decreasing order
        System.out.println("Stars in decreasing order:");

        for (i = 10; i >= 1; i--) {
            for (j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}