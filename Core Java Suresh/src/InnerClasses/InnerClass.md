1. What is the Inner Classes
Ans:- we can inheritance and encapsultion concepts use in Extraordinary level
     then it is called Inner Class. to reduce the scope visibility to others
     like private variable can access in the inner classes
     dont show the class to others can use Inner Classes
2. How Many Types of inner Classes
Ans:-
   1) Non Static inner Classes(nested Class)
   2) static Inner Classes(nested Class)
   3) Local Inner Classes
   4) Anonymous Inner Classes/Anonymous Classes
3. Can We have more than one innerClass in a given class?
Ans:- yes, but Class name should be Unique
Example:-
   public class innerClass {
   public static void main(String[] args) {
   System.out.println("innerClass");
   }
   class inner1{

   }
   class inner2{

   }
   }
4. How can recognize any generated class file as outerclass or innerclass
Ans:- By using Naming Convention like file name as *outerClass$innerClass.class*
      or using inside the class file we have innerclass keyword
5. can we Create a public/private/protected Inner Class
Ans:- Yes, We can create
   public class innerClass {
   public static void main(String[] args) {
   System.out.println("innerClass");
   }
   public class inner1{
   }
   private class inner2{
   }
   protected class inner3{
   }
   class inner4{//default
   }
   }
6. can we create a static/abstract/final innerclass?
Ans:- Yes can create
7. how can you create the instance of inner classes
Ans:-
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
8. Can an innerClass Extend any non -abstract Class?
Ans:- Yes It can access 