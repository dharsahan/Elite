import java.util.Scanner;

public class Day17f5 {
    public static void main(String[] args) {
        int a = new Scanner(System.in).nextInt();
        int c =0;
        int s = Integer.toString(a).length();
        while(a>0){
            c++;
            a/=10;
        }
        System.out.println(c);
        System.out.println(s);
    }
}