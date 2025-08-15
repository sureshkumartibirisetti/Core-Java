package FileHandling;

import java.io.*;

public class WriteFileWriter {
    public static void main(String[] args) throws IOException {
        File f=new File("./Core Java Suresh/src/FileHandling/WriteFile1.txt");
        if(f.exists()){
           f.delete();
        }
        f.createNewFile();
        String s="wow its second method of file writer";
        FileWriter fw=new FileWriter(f);
        for(char ch:s.toCharArray()){
            fw.write((int)(ch));
        }
        BufferedReader br=new BufferedReader(new FileReader(f));
        int a;
        while((a=br.read())!=-1){
            System.out.print((char)(a));
        }
        br.close();
        fw.close();


    }
}
