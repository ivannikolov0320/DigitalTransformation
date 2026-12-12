package gr.aueb.dt.ch7;

public class StrEqualAndCompare {

    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "hello";

        System.out.println("Equality: " + str1.equals(str2));

        System.out.println("Comparison: " + str1.compareTo(str2));

        System.out.println("Equality(ignore case): " + str1.equalsIgnoreCase(str2));
        System.out.println("Comparison(ignore case): " + str1.equalsIgnoreCase(str2));

    }
}
