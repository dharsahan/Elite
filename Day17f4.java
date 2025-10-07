import java.util.Scanner;

public class Day17f4 {
    public static void main(String[] args) {
        int a = new Scanner(System.in).nextInt();
        int ta = a;
        int b = 0;
        while(a>0){
            b=b*10+a%10;
            a/=10;
        }
        if(ta==b){
            System.out.println("    palindrome");
        }else{
            System.out.println("not palindrome");
        }
}
}
