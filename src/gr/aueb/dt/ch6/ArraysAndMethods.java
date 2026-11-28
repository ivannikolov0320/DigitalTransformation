package gr.aueb.dt.ch6;

public class ArraysAndMethods {

    public static void main(String[] args) {

        // Declare and initialize the array
        int[] scores = {10, 20, 30, 40, 50};

        // Declare and initialize the indexes
        int low = 1;
        int high = 3;

        // Pass the entire array to the printArray method
        System.out.println("Entire array:");
        printArray(scores);

        // Pass the array and the indexes to the printSlice method
        System.out.println("Array slice:");
        printSlice(scores, low, high);
    }

    // Prints all elements of the array
    public static void printArray(int[] arr) {

        // Iterate directly over all array elements
        for (int element : arr) {
            System.out.println(element);
        }
    }

    // Prints the array elements from index low to index high
    public static void printSlice(int[] arr, int low, int high) {

        // Iterate from the low index to the high index
        for (int i = low; i <= high; i++) {
            System.out.println(arr[i]);
        }
    }
}