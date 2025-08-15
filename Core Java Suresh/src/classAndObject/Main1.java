package classAndObject;

import java.util.ArrayList;
import java.util.Arrays;

public class Main1 {

    public static void main(String[] args) {
        ArrayList<Student> list=new ArrayList<>();
        list.add(new Student(11,"SURESH",25,"kumatr"));
        list.add(new Student(10,"SURESH",25,"kumatr"));
        list.add(new Student(12,"SURESH",25,"kumatr"));
        for(Student i:list){
            System.out.println(i);
        }

    }
}
