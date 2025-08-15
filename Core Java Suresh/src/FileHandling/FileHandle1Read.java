package FileHandling;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/** ABSOLUTE PATH(FULL PATH):-
 *        containing the full path
 *        ex:- D:\Suresh\Core Java\Core Java Suresh\src\FileHandling
 *  RELATIVE PATH:-
 *        Using  relative Path
 *        ex:-  ../folder/file
 *  SEPARATORS:-
 *        \-using-> \\
 *        /
 *
 * ---------------------------------------------------------------------------
 * Methods             return          explanantion
 * ------------------------------------------------------
 * f.createNewFile()- return boolen-if file exists return false/if file doesn't exist create new file and return true
 * f.exists()       - return boolean-if file is exist return true /if file doesn't exist return false
 * f.delete()       - return boolean-if file is exists delete the file return true/if file doesn't exist return false
 * f.canWrite()     - return boolean-if file is only have read access then return false otherwise return true
 * f.setWritable()  - return boolean-if file can operate mention true int the parenthesis to make an file into writable access otherwise read only access
 * f.mkdir()        - return boolean-ex:- ./folder/subfolder/ if folder doesn't exists then return false otherwise create subfolder return true
 * f.mkdirs()       - return boolean-ex:- ./folder/subfolder/ if folder doesn't exists then create folder then after also craete subFolder also
 * f.list()         - return Array  -ex:- what we mention path print the entire files and folder in that folder
 * f.listFiles()    - return Array  -ex:- what we mention path print the entire files and folder in that folder with absolute paths
 * f.getAbsolutePath()-return String-ex:- return the absolute path
 * f.getParent()    - return String -ex:- return the absolute poth of parent folder
 * f.lastModified() - return a long number -ex:- we can see the number as ex:- new Date(f.lastModified()));
 */
public class FileHandle1Read {
    public static void main(String[] args) throws IOException {
//        /Core Java Suresh/src/FileHandling
        File f=new File("D:\\Suresh/Core Java/Core Java Suresh/src/FileHandling/readAndWite.java");
        //create new file it return true //if file is exist's return false
//        System.out.println(f.createNewFile());
        //if file is exists delete the file return true//if file doesn't exist return false
//        System.out.println(f.delete());
        //if file is exist return true //if file doesn't exist return false
//        System.out.println(f.exists());
        //If file is exist delete the file then create the file //create the file
//        if(f.exists()){
//            f.delete();
//        }
//        f.createNewFile();
        //Check if file is Hidden return true
//        if(f.isHidden()){
//            System.out.println("Hidden file");
//        }else{
//            System.out.println("Not Hidden");
//        }
//        System.out.println(f.canWrite());
//        System.out.println(f.setWritable(false));
//        System.out.println(f.canWrite());
//          f.mkdirs();
//        System.out.println(Arrays.toString(f.listFiles()));
//        System.out.println(((Object) f.getAbsolutePath()).getClass());
//        System.out.println(((Object)new int[]{1,2,3}).getClass());
//          f.createNewFile();
            f.delete();


    }
}
