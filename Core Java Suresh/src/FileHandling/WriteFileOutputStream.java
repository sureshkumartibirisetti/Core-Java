package FileHandling;

import java.io.*;

public class WriteFileOutputStream {
    public static void main(String[] args) throws IOException {
        File f=new File("./Core Java Suresh/src/FileHandling/WriteFile.txt");
        if(f.exists()){
            f.delete();
        }
        f.createNewFile();
        String s="Hero Always be a Hero";
        FileOutputStream fos=new FileOutputStream(f);
       for(char ch:s.toCharArray()){
           fos.write((int)(ch));
       }
        fos.close();
        BufferedReader br=new BufferedReader(new FileReader(f));
       int a;
       while((a=br.read())!=-1){
           System.out.print((char)(a));
       }
       br.close();
    }
}
