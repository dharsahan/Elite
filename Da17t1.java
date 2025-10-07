import java.util.Scanner;

public class Da17t1 {
    static Scanner in = new Scanner(System.in);
    public static void main(String[] args) {
        String s = in.nextLine().toLowerCase();
        int[] f = new int[26];
        int max = 0;
        int maxi = 0;
        for (char e : s.toCharArray()) {
            
                int i = e - 'a';
                f[i]++;
                if (f[i] > max) {
                    maxi = i;
                    max = f[i];
                    
                }           
        }
        System.out.println((char) (maxi + 'a'));
    }
}
