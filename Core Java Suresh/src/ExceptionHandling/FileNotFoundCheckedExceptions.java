package ExceptionHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class FileNotFoundCheckedExceptions {
    public static void main(String[] args) throws FileNotFoundException, IOException, SQLException {
        File fs=new File("c:resume.pdf");
        FileInputStream text=new FileInputStream(fs);
        System.out.println(fs);

    }
}
