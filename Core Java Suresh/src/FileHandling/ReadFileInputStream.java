package FileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadFileInputStream {
    public static void main(String[] args) throws IOException {
        File f=new File("./Core Java Suresh/src/FileHandling/ReadFile.txt");
        if(!f.exists()){
            f.createNewFile();
        }
        FileInputStream f1=new FileInputStream(f);
        int a;
        while((a=f1.read())!=-1){
            System.out.println((char)(a));
        }
//        System.out.println((char)(f1.read()));


    }
}
