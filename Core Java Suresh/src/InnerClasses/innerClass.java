package InnerClasses;

/**
 * 1. Can we have more than one class in a java file
 * Ans:-  yes In a file containg more than one class file
 * 2. can we have more than one public class in a java file
 * Ans:- No It cannot possible bacause file name should be class name if mention pubic
 * 3. How many Class files will be generated when multiple classes are present in java file
 * Ans:-
 * what is the inner class
 * //4 types of inner Classes:-
 *    * Non-Static Inner Classes
 *    * local Inner Classes
 *    * Static Inner Classes
 *    * Anonymous Inner Classes / Anonymous Classes
 *
 */
public class innerClass {
    private int id=101;
    public static void main(String[] args) {
        System.out.println("innerClass");
        innerClass i=new innerClass();
        inner1 i1=i.new inner1();
        inner2 i2=new innerClass().new inner2();
        inner3 i3=new innerClass().new inner3();
        i3.add3();
        System.out.println("--------");
        i1.add();
        i2.add1();
    }
    public class inner1{
        public void add(){
            System.out.println(id);
        }
    }
    private class inner2{
        public void add1(){
            System.out.println(id);
        }
    }
    protected class inner3{
        public void add3(){
            inner1 i3=new innerClass().new inner1();
            System.out.println(id);
            i3.add();
        }

    }
    class inner4{//default
    }
   public abstract class inner5{
    }
    private final class inner6{
    }
    protected static class inner7{
    }
}
class innerClass2{
    int a=100;
    public void add(){
        innerClass2 i=new innerClass2();
        System.out.println(i.a);
    }
}
class innerclass3{
    public static void main(String[] args) {
        System.out.println("innerClass3");
    }
}

