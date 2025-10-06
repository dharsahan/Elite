public class l {
    public static void main(String[] args) {
        String s1="abc";
        String s2="12345";
        int l=s1.length()+s2.length();
        StringBuffer obj=new StringBuffer();
        for(int i=0;i<l;i++){
            if(i<s1.length()){
                obj=obj.append(s1.charAt(i));
            }
            if(i<s2.length()){
                obj=obj.append(s2.charAt(i));
            }
        }
        System.out.println(obj);
    }
}
