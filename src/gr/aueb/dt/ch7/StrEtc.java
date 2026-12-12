package gr.aueb.dt.ch7;

public class StrEtc {
    public static void main(String[] args) {

        String s = "Athens University of Economics and Business";
        String [] tokens = s.split(" +");

        for(String token : tokens){
            System.out.println(token);
        }

        String s1 = "Digital";
        String s2 = "Transformation";
        String s3 = s1 + "" + s2;
        String s4 = s1.concat(" ").concat(s2);

        String s5 = "Thanasis";
        String trimmed = s5.trim();

        String upper = trimmed.toUpperCase();
        String lower = trimmed.toLowerCase();

        String s6 = "Athens";
        String s7 = "athens";
        boolean areEqual = s6.toUpperCase().equals(s7.toUpperCase());

        char firstChar = s6.charAt(0);
        char lastChar = s6.charAt(s6.length() - 1);

        int position = s6.indexOf("Abc");

        if(position == -1){
            System.out.println("The character 'Abc' is found at the index: " +  position);
        }
        else{
            System.out.println("The character 'Abc' is not found at the index: " +  position);
        }
    }
}
