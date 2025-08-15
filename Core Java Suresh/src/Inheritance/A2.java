package Inheritance;

class A1
{
    java.util.Scanner sc=new java.util.Scanner(System.in);
    long l=sc.nextLong();
    boolean b=sc.nextBoolean();
    void m1()
    {
        System.out.println("m1");
        System.out.println(l);
        System.out.println(b);
    }
}
class A2 extends A1
{
    double d1=sc.nextDouble();
    String s=sc.next();
    public static void main(String[]args)
    {
        A2 obj=new A2();
        obj.m1();
        System.out.println(obj.d1);
        System.out.println(obj.s);

    }
}
