
package gr.aueb.dt.review;

import java.util.Scanner;

public class LowAndHighIndex {

    public static int[] findLowAndHighIndex(int[] array, int key) {

        for (int i = 0; i < array.length; i++) {

            if (array[i] == key) {
                return new int[]{i, i + 2};
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int key = scanner.nextInt();

        int[] result = findLowAndHighIndex(array, key);

        System.out.println("Low index: " + result[0]);
        System.out.println("High index: " + result[1]);

        scanner.close();
    }
}
