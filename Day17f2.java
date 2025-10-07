import java.util.Scanner;

public class Day17f2 {
    static Scanner in = new Scanner(System.in);
    public static void main(String[] args) {
        String s  =in.nextLine().toLowerCase();
        int[] f = new int[26];
        int max =0;
        int maxi =0;
        for(char e:s.toCharArray()){
            f[(e-'a')]++;
            
        }
        for(int i =0;i<26;i++){
            if(max<f[i]){
                maxi =i;
                max = f[i];
            }
        }
        
        System.out.println((char)(maxi+97));
    
    }
}
