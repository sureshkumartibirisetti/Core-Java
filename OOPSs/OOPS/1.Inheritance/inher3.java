/* create a java application where we have one class it contains one non static method has float 
and it is going to return nothing we have a static method m2 having parameter has int it's going
 to return string value these class inherits another class it contains a static variable and a
  non static method m3 having parameter has string going to return nothing. Invoke all these properties under the main method */

  class A 
  {
    static java.util.Scanner sc=new java.util.Scanner(System.in);
    void m1(float f)
    {
        System.out.println("m1");//4
         System.out.println(f);//5
    }
    static String m2(int a)
    {
         System.out.println("m2");//7
          System.out.println(a);//8
          return sc.next();//9,10
    }
  }
  class B extends A 
  {
    static double d=sc.nextDouble();//1
    void m3(String s1)
    {
         System.out.println("m3");//12
           System.out.println(s1);//13
    }
  }
  class C extends B 
  {
    static int n=sc.nextInt();//2
    void m4(String s)
    {
      System.out.println("m3");//15
      System.out.println(s);//16
    }
   
    public static void main(String[]args)
    {
      C obj =new C();
      obj.m1(sc.nextFloat());//3
      System.out.println(m2(sc.nextInt()));//6
      obj.m3(sc.next());//11
      obj.m4(sc.next());//14
         

    }
  }