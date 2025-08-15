/* 

import java.util.Scanner;
abstract class Ac1{
    static Scanner sc=new Scanner(System.in);
    abstract int m1(boolean a);
    void m2(float b){
        System.out.println("m2");
        System.out.println(b);
    }
}
class A{
    static Ac1 obj=new Ac1(){
        int m1(boolean a){
            System.out.println("m1");
            System.out.println(a);
            return sc.nextInt();
        }
    };
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        obj.m1(sc.nextBoolean());
        obj.m2(sc.nextFloat());
    }
} */
/* 
output
true
m1
true
4
124.36
m2
124.36*/


/*create a java application where we have one interface, which contains two abstract methods then provide an implementation for
 this interface by using an anonymous inner class and then invoke all these methods under main by providing dynamic inputs. */
/* 
 import java.util.Scanner;
 interface I1{
    static Scanner sc=new Scanner(System.in);
    void m1(int a);
    void m2(String b);
 }
 class A{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    	I1 obj=new I1(){
        public void m1(int a){
            System.out.println("m1");
            System.out.println(a);
        }
        public void m2(String b){
            System.out.println("m2");
            System.out.println(b);
        }
    };
    obj.m1(sc.nextInt());
    obj.m2(sc.next());
}
 } */

 /*output
12
m1
12
hello
m2
hello
  */

  /*create a java application where we have one abstract class it contains one abstract method, one defined method, and one
   parameterized constructor, and one interface it contains one abstract method and one defined method then, provide the 
   implementation for both abstract class and interface by using anonymous inner classes by providing dynamic inputs */
/* 
   import java.util.Scanner;
    abstract class Ac1{
        static Scanner sc=new Scanner(System.in);
        abstract void m1(int a);
        static void m2(){
            System.out.println("m2");
        }
        Ac1(String b){
            System.out.println("para Ac1");
            System.out.println(b);
        }
    }
    interface I1{
        void m3(float c);
        default void m4(){
            System.out.println("m4");
        }
    }
    class Test{
        public static void main(String[] args) {
            
            Scanner sc=new Scanner(System.in);
            Ac1 obj=new Ac1(sc.next()){
                void m1(int a){
                    System.out.println("m1");
                    System.out.println(a);
                }
            };
            I1 obj1=new I1(){
                public void m3(float c){
                    System.out.println("m3");
                    System.out.println(c);
                }
            };
            obj.m1(sc.nextInt());
            Ac1.m2();
            obj1.m3(sc.nextFloat());
            obj1.m4();
        }
    }
    */
/*hello
para Ac1
hello
48
m1
48
m2
78.125
m3
78.125
m4 */

/* 
import java.util.Scanner;
abstract class A{
    static Scanner sc=new Scanner(System.in);
    abstract void m1(String x);
    abstract void m2(float y);
    void m3(){
        System.out.println("m3");
    }
    A(int a){
        System.out.println("para A");
        System.out.println(a);
    }

static class B extends A{
    void m1(String x){
        System.out.println("m1");
    }
    void m2(float y){
        System.out.println("m2");
    }
    B(){
        super(sc.nextInt());
        System.out.println("para B");
    }
    public static void main(String[] args) {
        B obj=new B();
            obj.m1(sc.next());
            obj.m2(sc.nextFloat());
            obj.m3();
    }
}
} */
/* 
output
10
para A
10
para B
hello
m1
1.8
m2
m3 */

/*create a java application where we have one class it contains 1 non static method and one parameterized constructor, inside this 
class we have another class like abstract class which contains 2 abstract methods. provide the implementation for the abstract class
using an anonymous inner class and invoke all the properties under main method of sepearate class like Test by providing dyanamic inputs.
 */
/* 
 import java.util.Scanner;
 class A{
    static Scanner sc=new Scanner(System.in);
    void m1(int a){
        System.out.println("m1");
        System.out.println(a);
    }
    A(boolean b){
        System.out.println("para");
        System.out.println(b);
    }
    abstract class B{
        abstract void m2();
        abstract void m3(float c);
    }
 }
 class Test extends A{
    static Scanner sc=new Scanner(System.in);
        A obj=new A(sc.nextBoolean()){
            void m2(){
                System.out.println("m2");
            }
            void m3(float c){
                System.out.println("m3");
                System.out.println(c);
            }
        };
        public static void main(String[] args) {
            Test obj1=new Test();
            obj1.m1(sc.nextInt());
            obj1.m2();
            obj1.m3(sc.nextFloat());
        }
 }  */                                           

 /*create a java application where we have one class it contains 1 abstract method, 1 non static method and one parameterized 
 constructor, inside this class we have 2 abstract classes which contains 2 abstract methods each. provide the implementation for 
 the outer abstract class by inheriting it into a concrete class like Test and provide the implementation for inner abstract classes 
 using anonymous inner classes and invoke all the properties under main method of Test class. */
/* 
 import java.util.Scanner;
 abstract class A{
    static Scanner sc=new Scanner(System.in);
    abstract void m1(int a);
    void m2(){
        System.out.println("m2");
    }
    A(boolean b){
        System.out.println("para A");
    }
    abstract class B{
        abstract void m3(String c);
        abstract void m4(float d);
    }
    abstract class C{
        abstract void m5(float e);
        abstract void m6(int f);
    }
 } 
 class Test{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    A obj1=new A(sc.nextBoolean()){
        void m1(int a){
            System.out.println("m1");
        }
    };
    A.B obj2=obj1.new B(){
        void m3(String c){
            System.out.println("m3");
            System.out.println(c);
        }
        void m4(float d){
            System.out.println("m4");
            System.out.println(d);
        }
    };
    A.C obj3=obj1.new C(){
        void m5(float e){
            System.out.println("m5");
            System.out.println(e);
        }
        void m6(int f){
            System.out.println("m5");
            System.out.println(f);
        }
    };

   
        obj1.m1(sc.nextInt());
        obj1.m2();
       
        obj2.m3(sc.next());
        obj2.m4(sc.nextFloat());
    
        obj3.m5(sc.nextFloat());
        obj3.m6(sc.nextInt());
    }
 }*/

 /*true
para A
122
m1
m2
hello
m3
hello
5.33
m4
5.33
46.32
m5
46.32
7894
m5
7894 */