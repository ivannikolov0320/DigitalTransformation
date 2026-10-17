package gr.aueb.dt.ch3;

import java.util.Scanner;

public class MenuAppWhileDo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (true) {
            System.out.println("Choose an option:");
            System.out.println("1. Insert an product");
            System.out.println("2. Delete a product");
            System.out.println("3. Exit");

            if(choice == 3){
                break;

            }
        }
    }
}
