package Polymorphism;

/**
 * compile-time polymorphism is during at compile time and  can acheieved by using method
 * overloading then it is called compile time polymorphism
 * example:
 *     same method name different parameters
 *     ex: System.out.println()-> in paraenthesis using different methods
 *
 *
 */
public class MethodOverloading {
    public void add(int a,int b){
        System.out.println(a+b);
    }
    public void add(int a, int b,int c){
        System.out.println(a+b+c);
    }

    public static void main(String[] args) {
        MethodOverloading mo=new MethodOverloading();
        mo.add(2,3);
        mo.add(2,4,6);

    }
}
