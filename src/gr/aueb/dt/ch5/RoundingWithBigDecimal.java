package gr.aueb.dt.ch5;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class RoundingWithBigDecimal {

    public static void main(String[] args) {

        // Declare and initialize the BigDecimal variables
        BigDecimal number = new BigDecimal("123.456789");
        BigDecimal roundedNumber = new BigDecimal("3.14159");
        BigDecimal result = new BigDecimal("0.0");

        // Divide the first number by the second number
        // and round the result to two decimal places
        result = number.divide(
                roundedNumber,
                2,
                RoundingMode.HALF_UP
        );

        // Display the result
        System.out.println("First number: " + number);
        System.out.println("Second number: " + roundedNumber);
        System.out.println("Division result: " + result);
    }
}