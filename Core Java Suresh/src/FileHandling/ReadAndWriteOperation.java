package FileHandling;

import java.io.*;

public class ReadAndWriteOperation {
    public static void main(String[] args) throws IOException {
        File f=new File("./Core Java Suresh/src/FileHandling/ReadWriteFile.txt");
//        if(f.exists()){
//            f.delete();
//        }
//        f.createNewFile();
        String et=new String();
        BufferedReader br=new BufferedReader(new FileReader(f));
        String l="";
        while((l=br.readLine())!=null){
            et+=l+"\n";
        }
        String s="suresh Kumar";
        BufferedWriter bw=new BufferedWriter(new FileWriter(f));
        bw.write(et+s);
        bw.flush();



    }
}
