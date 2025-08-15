package methods;
/*
Methods:-
--------------
1.user defined
2.pre defined
-----------------------
1.User Defined
* static method
* non static method
* instance method
* parameterized method
* void type method
----------------------------
2.pre defined
* math.max()
* split().....
 */
public class typesOfmethods {
    //Instance / non static/void/methods
    void print(){
        System.out.println("void method");
    }
    //parameterized
    void parameterized(String name){
        System.out.println("hello "+name);
    }
    //static method
    static void staticMethod(){
        System.out.println("Static method");
    }
    //return type method
    static int returnType(){
        return 20;
    }

    public static void main(String[] args) {
        staticMethod();
        typesOfmethods obj=new typesOfmethods();
        obj.parameterized("suresh");
        obj.print();
        System.out.println(returnType());

    }
}
