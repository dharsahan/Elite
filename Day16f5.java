import java.io.*;
public class Day16f5 {
    public static void main(String[] args) throws IOException {
        FileWriter filew = new FileWriter("abc1.txt",true);
        FileReader filer = new FileReader("abc.txt");
        System.out.println("\n");
        String d1;
        BufferedReader br = new BufferedReader(filer);
        BufferedWriter bw = new BufferedWriter(filew);
        while ((d1 = br.readLine())!= null) {
            bw.write(d1);
            bw.newLine();
        }
        br.close();
        bw.close();
        filer.close();
        filew.close();

    }
}
