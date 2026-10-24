package gr.aueb.dt.ch4;

public class SumMulApp {

    public static void main(String[] args) {

        int sum = 0;
        int mul = 0;

        for(int i = 1; i<=10; i++){
            sum += i;
            mul += i;
            System.out.println("Iteration:" + i);
        }

        System.out.println("Sum:" + sum);
        System.out.println("Mul:" + mul);
    }
}
