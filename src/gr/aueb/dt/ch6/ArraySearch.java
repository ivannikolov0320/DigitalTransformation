package gr.aueb.dt.ch6;

public class ArraySearch {

    public static void main(String[] args) {

        // Declare and initialize a sorted array
        int[] arr = {10, 20, 30, 40, 50};

        // Declare and initialize the value we are searching for
        int value = 30;

        // Declare and initialize the result variables
        int linearResult = -1;
        int binaryResult = -1;

        // Search for the value using linear search
        linearResult = linearSearch(arr, value);

        // Search for the value using binary search
        binaryResult = binarySearch(arr, value);

        // Display the result from linear search
        if (linearResult != -1) {
            System.out.println(
                    "Linear search: The element was found at index "
                            + linearResult
            );
        } else {
            System.out.println(
                    "Linear search: The element was not found."
            );
        }

        // Display the result from binary search
        if (binaryResult != -1) {
            System.out.println(
                    "Binary search: The element was found at index "
                            + binaryResult
            );
        } else {
            System.out.println(
                    "Binary search: The element was not found."
            );
        }
    }

    // Searches for an element by checking every array position
    public static int linearSearch(int[] arr, int value) {

        // Traverse the array from the first to the last element
        for (int i = 0; i < arr.length; i++) {

            // Check if the current element is equal to the value
            if (arr[i] == value) {

                // Return the index where the value was found
                return i;
            }
        }

        // Return -1 if the value was not found
        return -1;
    }

    // Searches for an element in a sorted array
    public static int binarySearch(int[] arr, int value) {

        // Declare and initialize the search boundaries
        int low = 0;
        int high = arr.length - 1;
        int middle = 0;

        // Continue while there are elements in the search range
        while (low <= high) {

            // Calculate the middle index
            middle = low + (high - low) / 2;

            // Check if the middle element is the searched value
            if (arr[middle] == value) {
                return middle;
            }

            // Search in the right half
            if (arr[middle] < value) {
                low = middle + 1;
            } else {

                // Search in the left half
                high = middle - 1;
            }
        }

        // Return -1 if the value was not found
        return -1;
    }
}
