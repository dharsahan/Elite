import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class l1488 {
    public static void main(String[] args) {
        int[] rain = {1,2,0,0,2,1};
        List<Integer> prev  = new ArrayList<>();
        int[] ans = new int[rain.length];
        for(int i =0;i<rain.length;i++){
            if(rain[i]>0){
                ans[i] = -1;
                prev.add(rain[i]);
            }
            if(rain[i]==0){
                ans[i] = prev.getFirst();
                prev.removeFirst();
            }
            

        }

        System.out.println(prev);
        for (int i : ans) {
            System.out.print(i+" ");
        }
    }
}
