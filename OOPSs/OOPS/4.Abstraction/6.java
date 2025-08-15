/* Create a java application where we have one abstract class which contains three abstract methods and one parameterized constructor, inherit this class into three different concrete classes, and provide functionalities for all abstract methods in each class. We also have one concrete class test which contains a method display with parameter as Abstract class object and returns Abstract class,  invoke this method under main with the appropriate object input as a parameter and then this method has to invoke all the abstract class’ properties with respect to the parameter passed statically. */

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
	String m1(Boolean b){
		System.out.println("m2 in Cc1");
		return sc.next();
	}
	float m1(double c){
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
	String m1(Boolean b){
		System.out.println("m2 in Cc2");
		return sc.next();
	}
	float m1(double c){
		System.out.println("m3 in Cc2");
		return sc.nextFloat();
	}
	Cc2(){
		super(sc.nextInt());
		System.out.println("para Cc1");
	}
}
class Cc3 extends Ac1{
	int m1(float a){
		System.out.println("m1 in Cc3");
		return sc.nextInt();
	}
	String m1(Boolean b){
		System.out.println("m2 in Cc3");
		return sc.next();
	}
	float m1(double c){
		System.out.println("m3 in Cc3");
		return sc.nextFloat();
	}
	Cc3(){
		super(sc.nextInt());
		System.out.println("para Cc1");
	}
}
class Test{
	Ac1 display(Ac1 obj){
		obj.m1(sc.nextFloat());
		obj.m2(sc.nextBoolean());
		obj.m3(sc.nextDouble());
		return obj;
	}
	public static void main(String[] args){
		//Scanner sc=new Scanner(System.in);
		Test obj1=new Test();
		obj1.display(new Cc1());
		//obj1.display(new Cc2());
		//obj1.display(new Cc3());
	}
}