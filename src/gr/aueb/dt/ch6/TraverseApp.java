package gr.aueb.dt.ch6;

public class TraverseApp {

    public static void main(String[] args) {

        // Declare and initialize the array
        int[] scores = {10, 20, 30, 40, 50};

        // Standard for loop: iterates using an index
        // We have access to both the index and the element
        System.out.println("Standard for loop:");

        for (int i = 0; i < scores.length; i++) {
            System.out.println("Index: " + i + ", score: " + scores[i]);
        }

        // Enhanced for loop: iterates directly over the elements
        // We do not have access to the index
        System.out.println("Enhanced for loop:");

        for (int score : scores) {
            System.out.println("Score: " + score);
        }
    }
}