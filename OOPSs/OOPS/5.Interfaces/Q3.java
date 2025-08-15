/* Create a java application where we have two interfaces with respect to individual abstract methods, one abstract class which contains one parameterized constructor, one defined method, and one abstract method, we also have one concrete class which contains one defined method, then inherit all the templates into one concrete class to provide functionality for abstract methods and invoke all the methods under main by providing dynamic inputs. */

import java.util.Scanner;
interface I1{
	static Scanner sc=new Scanner(System.in);
	int m1(float z);
}
interface I2{
	float m2();
}
abstract class Ac1{
	
	Ac1(String a){
		System.out.println("para Ac1");
	}
	Boolean m3(){
		System.out.println("m3");
		return I1.sc.nextBoolean();
	}
	abstract String m4();
}
class Cc1 extends Ac1 implements I1,I2{
	static Scanner sc=new Scanner(System.in);
	public int m1(float z){
		System.out.println("m1");
		return sc.nextInt();
	}
	public float m2(){
		System.out.println("m2");
		return sc.nextFloat();
	}
	String m4(){
		System.out.println("m4");
		return sc.next();
	}
	Cc1(){
		super(sc.next());
		System.out.println("para cc1");
	}
	public static void main(String[] args){
		
		Cc1 obj=new Cc1();
		obj.m1(sc.nextFloat());
		obj.m2();
		obj.m3();
		obj.m4();
	}
}
/*
output
hello
para Ac1
para cc1
4.36
m1
4
m2
478.369
m3
true
m4
hello   */