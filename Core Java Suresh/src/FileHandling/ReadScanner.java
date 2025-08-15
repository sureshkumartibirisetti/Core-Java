package FileHandling;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ReadScanner {
    public static void main(String[] args) throws IOException {
        File f=new File("./Core Java Suresh/src/FileHandling/ReadFile1.txt");
        f.createNewFile();
        Scanner sc=new Scanner(f);
        while(sc.hasNext()){
            System.out.println(sc.nextLine());
        }
    }
}
