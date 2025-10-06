import java.util.Scanner;

public class Day16f2 {
    static Scanner in = new Scanner(System.in);
    public static void main(String... args) {
        String s = in.nextLine(); //.replaceAll("[^a-zA-z0-9]", "");

        StringBuilder sb = new StringBuilder(s);
        for(int i=0;i<sb.length();i++){
            if(!(Character.isDigit(sb.charAt(i))||(Character.isAlphabetic(sb.charAt(i))))){
                sb.deleteCharAt(i);
            }
        }
        
        System.out.println(sb);
    }
}
