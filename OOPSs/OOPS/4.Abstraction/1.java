/* Create a java application where we have one abstract class which contains 2 abstract methods one defined method and one parameterized
 constructor, inherit this class into a concrete class and provide functionality for these abstract methods and invoke all the 
 properties under the main method by providing Dynamic inputs */

 import java.util.Scanner;
 abstract class A
 {
    static Scanner sc=new Scanner(System.in);
    abstract int m1(String a);
    abstract float m2(char b);
    static boolean m3(double c)
    {
        System.out.println("m3");
        System.out.println(c);
        return sc.nextBoolean();
    }
    A(int d)
    {
        System.out.println("para A");
        System.out.println(d);
    }
 }
 class B extends A{
    int m1(String a)
    {
        System.out.println("B m1");
        System.out.println(a);
        return sc.nextInt();
    }
    float m2(char b)
    {
        System.out.println("B m2");
        System.out.println(b);
        return sc.nextFloat();
    }
    B(float z)
    {
        super(sc.nextInt());
        System.out.println("para B");
        System.out.println(z);   
    }
    public static void main(String[] args) {
        B obj=new B(sc.nextFloat());
        System.out.println(obj.m2(sc.next().charAt(0)));
        System.out.println(obj.m1(sc.next()));
        System.out.println(m3(sc.nextDouble()));
    }
 }
/* 
 output
 152.3
15
para A
15
para B
152.3
hhhh
B m2
h
4.36
4.36
king
B m1
king
4
4
78965.361254
m3
78965.361254
true
true*/