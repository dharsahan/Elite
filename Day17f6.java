import java.util.Scanner;

public class Day17f6 {
    static Scanner in = new Scanner(System.in);
    public static void main(String[] args) {
        int even =0 ,odd = 0;
        
            int a = in.nextInt();
            while(a>0){
            int r =a%10;
            if(r%2==0){
                even++;
            }else{
                odd++;
            }
            a/=10;
        }
        System.out.println(even);
        System.out.println(odd);
    }
}
