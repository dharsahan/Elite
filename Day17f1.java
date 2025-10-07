import java.util.ArrayList;
import java.util.List;

public class Day17f1 {
    static boolean isVowel(char e){
        String vow = "aeiouAEIOU";
        boolean isv = false;
        for(char a:vow.toCharArray()){
            if(a==e){
                isv = true;
            }
        }
        return isv;

    }
    public static void main(String[] args) {
        String s = " An apple is on table";
        String[] arr = s.trim().split("\\s+");
        List<String> arr1 = new ArrayList<>();
        int c =0;
        for(String e:arr){
            if(isVowel(e.charAt(0))){
                c++;
                arr1.add(e);
            }
        }
        System.out.println(c+ " "+arr1);
    }
}