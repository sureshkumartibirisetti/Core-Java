package FileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/**Different ways of reading the data from text files
 * ->FileInputStream
 * ->Scanner
 * ->FileReader
 * ->BufferedReader
 *
 */
public class ReadAndWrite {
    public static void main(String[] args) throws IOException {
        File f=new File("D:\\Suresh\\Core Java\\Core Java Suresh\\src\\FileHandling/suresh.txt");
//        File f1=new File("./Core Java Suresh/src/FileHandling/suresh1.txt");
//        System.out.println(f1.createNewFile());
//        File f1=new File("./suresh.txt");
        if(!f.exists()){
           f.createNewFile();
        }
        System.out.println(f.exists());
        FileInputStream fil=new FileInputStream(f);
        int a;
        while((a=fil.read())!=-1){
            System.out.print((char)(a));
        }

    }
}
