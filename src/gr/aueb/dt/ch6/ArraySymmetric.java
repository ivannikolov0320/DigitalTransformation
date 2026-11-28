package gr.aueb.dt.ch6;

public class ArraySymmetric {

    public static void main(String[] args) {

        // Declare and initialize the array
        int[] arr = {1, 2, 3, 2, 1};

        // Declare and initialize the result
        boolean isSymmetric = false;

        // Call the method
        isSymmetric = isSymmetric(arr);

        // Display the result
        if (isSymmetric) {
            System.out.println("The array is symmetric.");
        } else {
            System.out.println("The array is not symmetric.");
        }
    }

    /**
     * Checks if an array is symmetric.
     *
     * @param arr the array to check
     * @return true if the array is symmetric, otherwise false
     */
    public static boolean isSymmetric(int[] arr) {

        // Compare elements from the beginning and the end
        for (int i = 0; i < arr.length / 2; i++) {

            // Compare the current element with its corresponding
            // element from the other end of the array
            if (arr[i] != arr[arr.length - 1 - i]) {
                return false;
            }
        }

        // All corresponding elements are equal
        return true;
    }
}
