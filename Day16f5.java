import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.*;
public class Day16f5 {
    public static void main(String[] args) throws IOException {
        FileWriter filew = new FileWriter("abc.txt",true);
        filew.append("hi hello");
        filew.close();
        FileReader filer = new FileReader("abc.txt");
        String Data = filer.readAllAsString();
        filer.close();
        System.out.println(Data);

    }
}
