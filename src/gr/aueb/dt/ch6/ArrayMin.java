package gr.aueb.dt.ch6;

public class ArrayMin {

    public static void main(String[] args) {

        // Declare and initialize the array
        int[] arr = {25, 10, 5, 40, 15};

        // Declare and initialize the result
        int minIndex = 0;

        // Call the method and store the returned index
        minIndex = getMinIndex(arr);

        // Display the index and the minimum value
        System.out.println("Index of minimum value: " + minIndex);
        System.out.println("Minimum value: " + arr[minIndex]);
    }

    /**
     * Returns the index of the minimum value in the array.
     *
     * @param arr the array to search
     * @return the index of the minimum value
     */
    public static int getMinIndex(int[] arr) {

        // Assume that the first element is the minimum
        int minIndex = 0;

        // Start from index 1 because index 0 is already the minimum candidate
        for (int i = 1; i < arr.length; i++) {

            // Check if the current element is smaller
            // than the current minimum element
            if (arr[i] < arr[minIndex]) {

                // Update the index of the minimum value
                minIndex = i;
            }
        }

        // Return the index of the minimum value
        return minIndex;
    }
}