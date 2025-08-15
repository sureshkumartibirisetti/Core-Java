/*create a java application where we have one class like A1 having two instance variables like long and Boolean and
 we have one non static method like m1 having no parameters and no return types print those two variables under these
  method and we have another class like A2 which inherits A1 having two instance variables like double and string
   invoke all these properties under main method of A2 class  by providing dynamic inputs.*/

   class A1 
   {
    static java.util.Scanner sc=new java.util.Scanner(System.in);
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