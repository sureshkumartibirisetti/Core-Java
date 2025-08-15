package FileHandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ReadBufferedReader {
    public static void main(String[] args) throws IOException {
        File f=new File("./Core Java Suresh/src/FileHandling/ReadFile3.txt");
        f.createNewFile();
        FileReader fr=new FileReader(f);
        BufferedReader br=new BufferedReader(fr);
        int asciiCode;
        String text=new String();
        while((asciiCode=br.read())!=-1){
            text+=String.valueOf((char)asciiCode);
        }
        System.out.println(text);
        fr.close();
        br.close();
    }
}
