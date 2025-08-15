/* 
abstract class A{
  abstract void m1();
    {
    }
}
class B extends A
{
    void m1()
    {
        System.out.println("m1");
    }
    public static void main(String[] args) {
        B obj=new B();
        obj.m1();
    }
}
*/

/*  Create a java application where we have one abstract class that contains 2 undefined methods having parameters and return types, 
inherit this class into an concrete class and perform overriding for these methods and invoke all these methods under main by 
providing dynamic inputs  */
/* 
import java.util.Scanner;
abstract class A
{
    static Scanner sc=new Scanner(System.in);
    abstract int m1(String s);
    {
    }
    abstract float m2(boolean b);
    {
    }
}
class B extends A
{
    int m1(String s)
    {
        System.out.println("m1");
        return sc.nextInt();
    }
    float m2(boolean b)
    {
        System.out.println("m2");
        return sc.nextFloat();
    }
    public static void main(String[] args)
    {
        B obj =new B();
        System.out.println(obj.m1(sc.next()));
        System.out.println(obj.m2(sc.nextBoolean()));
    }
}*/
/* 
output
string
m1
123
123
true
m2
1.1
1.1 
*/


/* Create a java application where we have one class it contains 1 static method 1 non static method and 1 undefined method, inherit
 this class into another class and invoke all the properties under main method by providing dynamic inputs */

 import java.util.Scanner;
 abstract class A{
    static Scanner sc=new Scanner(System.in);
    static int m1(float a)
    {
        System.out.println("m1");
        return sc.nextInt();
    }
    String m2(int b)
    {
        System.out.println("m2");
        return sc.next();
    }
    abstract boolean m3(double c);
 }
 class B extends A{
    boolean m3(double c)
    {
        System.out.println("B m3");
        return sc.nextBoolean();
    }
    public static void main(String[] args) {
        B obj=new B();
        System.out.println(obj.m3(sc.nextDouble()));
        System.out.println(obj.m2(sc.nextInt()));
        System.out.println(m1(sc.nextFloat()));
    }
 }
/* 
 output
 147852.369
B m3
true
true
14
m2
hello
hello
4.5
m1
44
44  */