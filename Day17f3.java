public class Day17f3 {
    static int factorial(int n){
        if(n==1){
            return n;
        }
        return n*factorial(n-1);
    }    public static void main(String[] args) {
        int n =5;
        // int f=1;
        // for (int i = 1; i <=n; i++) {
        //     f*=i;
        // }
        System.out.println(factorial(n));
    }
}
