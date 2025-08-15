/* 
interface I1{
    int m1(float a);
    static boolean m2(){
        System.out.println("m2");
        return true;
    }
}
class Test{
    public static void main (String[] args){
        I1 obj=(a)->{
            System.out.println("m1 "+a);
            return 10;
        };
        obj.m1(2.3f);
        I1.m2();
    }
}*/
 /* output
 m1 2.3
m2 */

/* create a java application where we have one class it contains one parameterized constructor, one method with a parameter, and a
 return type, inside this class we have one interface it contains one abstract method and two defined methods, provide an 
 implementation for the interface and then invoke all the properties under main by providing dynamic inputs. */
/* 
 import java.util.Scanner;
 class A{
    static Scanner sc=new Scanner(System.in);
    A(int a){
        System.out.println("para A ");
        System.out.println(a);
    }
    boolean m1(float b){
        System.out.println("m1");
        return sc.nextBoolean();
    }
    interface I1{
        void m2(int c);
        default void m3(String d){
            System.out.println("m3");
            System.out.println(d);
        }
        default void m4(boolean e){
            System.out.println("m4");
            System.out.println(e);
        }
    }
 }
 class Test{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        A obj1=new A(sc.nextInt());
        A.I1 obj2=new A.I1(){
            public void m2(int c){
                System.out.println("m2");
                System.out.println(c);
            }
        };
        obj1.m1(sc.nextFloat());
        obj2.m2(sc.nextInt());
        obj2.m3(sc.next());
        obj2.m4(sc.nextBoolean());

    }
 }*/

/*output
 1018
para A
1018
5.36
m1
true
24
m2
24
okkk
m3
okkk
true
m4
true
 */

 /*create a java application where we have one interface it contains one abstract and one defined method, inside this interface we have
  two concrete classes with respect to individual methods, provide an implementation for the interface then invoke all these methods 
  under the main with dynamic inputs */

  import java.util.Scanner;
  interface I1{
    static Scanner sc=new Scanner(System.in);
    void m1(int a);
    class A{
        void m2(float b){
            System.out.println("m2");
            System.out.println(b);
        }
    }
    class B{
        void m3(String c){
            System.out.println("m3");
            System.out.println(c);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        I1 obj1=new I1(){
            public void m1(int a){
                System.out.println("m1");
                System.out.println(a);
            }
        };
        I1.A obj2=new I1.A();
        I1.B obj3=new I1.B();
        obj1.m1(sc.nextInt());
        obj2.m2(sc.nextFloat());
        obj3.m3(sc.next());
        
    }
  }
/*output
18
m1
18
7.321
m2
7.321
sandyy
m3
sandyy */