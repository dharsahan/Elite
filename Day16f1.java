import java.util.Scanner;

public class Day16f1 {
    static Scanner in = new Scanner(System.in);
    public static void main(String[] args) {
        String s = in.nextLine();
        for(char e:s.toCharArray()){
            if (Character.isLowerCase(e)) {
                System.out.print(Character.toUpperCase(e));
            }
            if (Character.isUpperCase(e)) {
                System.out.print(Character.toLowerCase(e));
            }
        }
    }
}
