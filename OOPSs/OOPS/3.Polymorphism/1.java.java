
/*Create a java application to satisfy compile time polymorphism and run time polymorphism in a single program?? */

import java.util.Scanner;
class A1{
    static Scanner sc=new Scanner(System.in);
    int m1(String s){
        System.out.println("m1 in A1");
        return sc.nextInt();
    }
    float m1(boolean b){
        System.out.println(b);
        return sc.nextFloat();
    }
}
class A2 extends A1{
    int m1(String s){
        System.out.println("m1 in A2");
        return sc.nextInt();
    }
public static void main(String[] args){
    A2 obj =new A2();
    obj.m1(sc.next());
}
}