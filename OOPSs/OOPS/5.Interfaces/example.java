/* Create a java application where we have one interface which contains two abstract methods and one defined method and one static method, inherit this interface into one concrete class to provide functionality for abstract methods and invoke these methods under main by providing dynamic inputs. */
/*
//import java.util.Scanner;
interface A{
	void m1();
	void m2();
	default void m3(){
		System.out.println("m3");
	}
	static void m4(){
		System.out.println("m4");
	}		
}
class B implements A{
	public void m1(){
		System.out.println("m1");
	}
	public void m2(){
		System.out.println("m2");
	}
	public static void main(String[] args){
		B obj=new B();
		obj.m1();
		obj.m2();
		obj.m3();
		A.m4();
	}		
} */



/* Create a java application it contains one interface like I1 having 2 undefined methods, inherit this interface into another interface like I2 having a variable, one defined and one undefined methods, then again inherit this interface into a concrete class and provide functionality for undefined methods and invoke all the properties under main method by providing dynamic inputs */

import java.util.Scanner;
interface I1{
	Scanner sc=new Scanner(System.in);
	void m1(int a);
	void m2(float b);	
}
interface I2 extends I1
{
	String z=sc.next();
	 void m1(int a);
	 void m2(float b);
	void m3();
	static void m4(){
		System.out.println("m4");
	}
}
class A implements I2{
	public void m1(int a){
		System.out.println("m1");
		System.out.println(a);
	}
	public void m2(float b){
		System.out.println("m2");
		System.out.println(b);
	}

	public void m3(){
		System.out.println("m3");
	}
	public static void main(String[] args){
		A obj=new A();
		obj.m1(sc.nextInt());
		obj.m2(sc.nextFloat());
		obj.m3();
		I2.m4();
	}		
} 
/*
output
12
m1
12
78.36
m2
78.36
m3
hello
m4  */










