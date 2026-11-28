package gr.aueb.dt.ch5;

public class ArraysAndMethods {

    public static void main(String[] args) {

        // Declare and initialize the array
        int[] scores = {10, 20, 30, 40, 50};

        // Call the method and pass the array as an argument
        printArray(scores);
    }

    // Method that receives an integer array as a parameter
    public static void printArray(int[] arr) {

        // Iterate over the array elements with an enhanced for loop
        for (int element : arr) {
            System.out.println(element);
        }
    }
}
