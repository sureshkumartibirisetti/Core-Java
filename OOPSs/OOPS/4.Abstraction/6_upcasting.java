/* Create a java application where we have one abstract class which contains three abstract methods and one parameterized constructor,
 inherit this class into three different concrete classes, and provide functionalities for all abstract methods in each class. We 
 also have one concrete class test which contains a method display with parameter as Abstract class object and returns Abstract class,
   invoke this method under main with the appropriate object input as a parameter and then this method has to invoke all the abstract
  class’ properties with respect to the parameter passed statically. */

import java.util.Scanner;
abstract class Ac1{
	static Scanner sc=new Scanner(System.in);
	abstract int m1(float a);
	abstract String m2(Boolean b);
	abstract float m3(double c);
	Ac1(int d){
		System.out.println("para Ac1");
		System.out.println(d);
	}
}
class Cc1 extends Ac1{
	int m1(float a){
		System.out.println("m1 in Cc1");
		return sc.nextInt();
	}
	String m2(Boolean b){
		System.out.println("m2 in Cc1");
		return sc.next();
	}
	float m3(double c){
		System.out.println("m3 in Cc1");
		return sc.nextFloat();
	}
	Cc1(){
		super(sc.nextInt());
		System.out.println("para Cc1");
	}
}
class Cc2 extends Ac1{
	int m1(float a){
		System.out.println("m1 in Cc2");
		return sc.nextInt();
	}
	String m2(Boolean b){
		System.out.println("m2 in Cc2");
		return sc.next();
	}
	float m3(double c){
		System.out.println("m3 in Cc2");
		return sc.nextFloat();
	}
	Cc2(){
		super(sc.nextInt());
		System.out.println("para Cc2");
	}
}
class Cc3 extends Ac1{
	int m1(float a){
		System.out.println("m1 in Cc3");
		return sc.nextInt();
	}
	String m2(Boolean b){
		System.out.println("m2 in Cc3");
		return sc.next();
	}
	float m3(double c){
		System.out.println("m3 in Cc3");
		return sc.nextFloat();
	}
	Cc3(){
		super(sc.nextInt());
		System.out.println("para Cc3");
	}
}
class Test{
	Ac1 display(Ac1 obj){
		obj.m1(Ac1.sc.nextFloat());
		obj.m2(Ac1.sc.nextBoolean());
		obj.m3(Ac1.sc.nextDouble());
		return obj;
	}
	public static void main(String[] args){
		Test obj1=new Test();
		obj1.display(new Cc1());
		//obj1.display(new Cc2());
		//obj1.display(new Cc3());
	}
}
/*
output

12
para Ac1
12
para Cc1
7.36
m1 in Cc1
7
true
m2 in Cc1
hello
789456321
m3 in Cc1
7.36
78
para Ac1
78
para Cc1
4
m1 in Cc2
789
true
m2 in Cc2
789.32
74120.320
m3 in Cc2
78.12 */