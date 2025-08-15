/* Create a java application where we have two interfaces with respect to individual abstract methods, inherit these interfaces into one more interface which contains one abstract method and one defined method, then inherit this interface into an abstract class where we have one parameterized constructor, one defined method and one abstract method, then inherit this class into a concrete class where we need to provide functionality for all the abstract methods and invoke all the properties under main by providing dynamic inputs. */


import java.util.Scanner;
interface I1{
	Scanner sc=new Scanner(System.in);
	void m1();
}
interface I2{
	void m2();
}
interface I3 {
	void m3();
	default void m4(){
		System.out.println("m4");
	}
}
abstract class Ac1 implements I1,I2,I3{
	Ac1(int a){
		System.out.println("para Ac1");
	}
	void m5(){
		System.out.println("m5");
	}
	abstract void m6();
}
class Cc1 extends Ac1{
	public void m1(){
		System.out.println("m1");
	}
	public void m2(){
		System.out.println("m2");
	}
	public void m3(){
		System.out.println("m3");
	}
	void m6(){
		System.out.println("m6");
	}
	Cc1(){
		super(sc.nextInt());
		System.out.println("para Cc1");
	}
	public static void main(String[] args){
		Cc1 obj=new Cc1();
		obj.m1();
		obj.m2();
		obj.m3();
		obj.m4();
		obj.m5();
		obj.m6();
	}
}
/*
output
12
para Ac1
para Cc1
m1
m2
m3
m4
m5
m6  */