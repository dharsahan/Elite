public class Day16f3 {
    public static void main(String[] args) {
        String a = "abcecvbhf";
        String b = "12345";
        int len1 = a.length();
        int len2 = b.length();
        StringBuffer sb = new StringBuffer();
        for(int i = 0;i<((len1<len2)?len1:len2);i++){
            sb.append(a.charAt(i));
            sb.append(b.charAt(i));
        }
        if(len1>len2){
            for(int i =len2 ;i<len1;i++){
                sb.append(a.charAt(i));
            }
        }if(len1<len2){
            for(int i =len1 ;i<len2;i++){
                sb.append(b.charAt(i));
            }
        }
        System.out.println(sb.toString());
    }
}
