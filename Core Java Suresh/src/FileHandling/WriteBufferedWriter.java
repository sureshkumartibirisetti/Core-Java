package FileHandling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteBufferedWriter {
    public static void main(String[] args) throws IOException {
        File f=new File("./Core Java Suresh/src/FileHandling/WriteFile2.txt");
        if(f.exists()){
            f.delete();
        }
        f.createNewFile();
        BufferedWriter bw=new BufferedWriter(new FileWriter(f));
        String s="suresh Kumar";
        bw.write(s);
        bw.flush();

    }
}
