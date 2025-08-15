/*create a java application where we have one class it contains two non static methods like m1 and m2 having 
parameters and return types we have another class which inherits the previous class these class contains a 
non static method like m3 having no return types and parameters has string invoke all these methods under
 main method of these class by providing dynamic inputs*/

class A 
{
    static java.util.Scanner sc=new java.util.Scanner(System.in);
    int m1(float f)
    {
        System.out.println("m1");
         System.out.println(f);
         return sc.nextInt();
    }
    String m2(byte b)
    {
     System.out.println("m2");
         System.out.println(b);
         return sc.next();   
    }
}

class B extends A 
{
     m3(string s)
    {
         System.out.println("m3");
         System.out.println(s);
    }
    public static void main(String[]args)
    {
        B obj=new B();
         System.out.println(obj.m1(sc.nextFloat()));
         System.out.println(obj.m2(sc.nextByte()));
         System.out.println(sc.next());
    }
}

/*
21.1
m1
21.1
23
23
2
m2
2
core
core
java
m3
j
22222
22222.0

*/