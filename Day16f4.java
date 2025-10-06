import java.util.Scanner;

public class Day16f4 {
    static Scanner in = new Scanner(System.in);
    public static void main(String[] args) {
        String s = in.nextLine().replaceAll("[^a-zA-z0-9]", "");
        String sb = new StringBuilder(s).reverse().toString();
        if(s.equalsIgnoreCase(sb)){
            System.out.println("palindrome");
        }else System.out.println("not Palindrome");
    }
}
