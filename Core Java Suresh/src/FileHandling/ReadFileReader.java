package FileHandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ReadFileReader {
    public static void main(String[] args) throws IOException {
        File f=new File("./Core Java Suresh/src/FileHandling/ReadFile2.txt");
        f.createNewFile();
        FileReader f1=new FileReader(f);
        int a;
        while((a=f1.read())!=-1){
            System.out.print((char)(a));
        }
        f1.close();
    }
}
