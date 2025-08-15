/* Create a java application where we have one abstract class, it contains 2 abstract methods, and inherit this class into another 
abstract class that contains 2 more abstract methods, one defined method, and one parameterized constructor, then inherit this class
 into a concrete class, provide partial functionality for the first abstract class and complete functionality for second abstract 
 class and then invoke all the properties under the main by providing dynamic inputs */

 import java.util.Scanner;
 abstract class AC1{
    static Scanner sc=new Scanner(System.in);
    abstract int m1(float a);
    abstract String m2(boolean b);
 }
 abstract class AC2 extends AC1{
    int m1(float c){
        System.out.println("m1");
        System.out.println(c);
        return sc.nextInt();
    }
    abstract double m3(int d);
    abstract Boolean m4(byte e);
    float m5(int f)
    {
        System.out.println("m5");
        System.out.println(f);
        return sc.nextFloat();
    }
    AC2(boolean x)
    {
        System.out.println("para of B");
        System.out.println(x);
    }
 }
 class CC1 extends AC2{
    String m2(boolean b){
        System.out.println("m2");
        System.out.println(b);
        return sc.next();
    }
    double m3(int d){
        System.out.println("m3");
        System.out.println(d);
        return sc.nextDouble();
    }
    Boolean m4(byte e){
        System.out.println("m4");
        System.out.println(e);
        return sc.nextBoolean();
    }
    CC1(){
        super(sc.nextBoolean());
        System.out.println("para CC1");
    }
    public static void main(String[] args) {
        CC1 obj=new CC1();
        obj.m1(sc.nextFloat());
        obj.m2(sc.nextBoolean());
        obj.m3(sc.nextInt());
        obj.m4(sc.nextByte());
        obj.m5(sc.nextInt());
    }
 }
/* 
 output
 true
para of B
true
para CC1
123.3
m1
123.3
4
true
m2
true
hello
45
m3
45
47852.369
1
m4
1
false
10
m5
10
4.69  */