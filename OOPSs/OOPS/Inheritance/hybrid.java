
class A
{
    static java.util.Scanner sc = new java.util.Scanner(System.in);
    String a=sc.next();
    static int m1()
    {
        System.out.println("m1");
        return sc.nextInt();
    }
    boolean m2()
    {
        System.out.println("m2");
        return sc.nextBoolean();
    }
}
    class B extends A
    {
        int b=sc.nextInt();
        static float m3()
        {
            System.out.println("m3");
            return sc.nextFloat();
        }
        double m4()
        {
            System.out.println("m4");
            return sc.nextDouble();
        }
    }
    class C extends B
    {
        float c=sc.nextFloat();
        static int m5()
        {
            System.out.println("m5");
            return sc.nextInt();
        }
        double m6()
        {
            System.out.println("m6");
            return sc.nextDouble();
        }
    }
    class D extends B{
        char d=sc.next().charAt(0);
        static byte m7()
        {
            System.out.println("m7");
            return sc.nextByte();
        }
        String m8()
        {
            System.out.println("m8");
            return sc.next();
        }
    }
    class G extends B{
        int e=sc.nextInt();
        static float m9()
        {
            System.out.println("m9");
            return sc.nextFloat();
        }
        double m10()
        {
            System.out.println("m10");
            return sc.nextDouble();
        }
    }
    class E extends C{
        boolean f=sc.nextBoolean();
        static void m11()
        {
            System.out.println("m11");
        }
        void m12()
        {
            System.out.println("m4");
        }
    }
    class F extends E{
        int g=sc.nextInt();
        static void m13()
        {
            System.out.println("m13");
        }
        void m14()
        {
            System.out.println("m14");
        }

    public static void main(String[] args)
    {
        F obj=new F();
        G obj1=new G();
        D obj2=new D();
        System.out.println(obj.a);
        System.out.println(m1());
        System.out.println(obj.m2());

        System.out.println(obj.b);
        System.out.println(m3());
        System.out.println(obj.m4());

        System.out.println(obj.c);
        System.out.println(m5());
        System.out.println(obj.m6());

        System.out.println(obj2.d);
        System.out.println(D.m7());
        System.out.println(obj2.m8());

        System.out.println(obj1.e);
        System.out.println(G.m9());
        System.out.println(obj1.m10());

        System.out.println(obj.f);
        E.m11();
        obj.m12();

        System.out.println(obj.g);
        m13();
        obj.m14();

    }
}