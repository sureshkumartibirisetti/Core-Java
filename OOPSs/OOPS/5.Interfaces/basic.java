/*
interface I1{
	int a=20;
	void m1();
	static void m2()
	{
		System.out.println("m2");
	}
	default void m3(){
		System.out.println("m3");
	}
}
class A implements I1{
	public void m1()
	{	
		System.out.println("m1");
	}
	public static void main(String[] args){
		A obj =new A();
		System.out.println(a);
		obj.m1();
		I1.m2();
		obj.m3();
	}
}*/

/*Create a java application where we have one interface which contains two abstract methods, inherit this interface into one concrete class to provide functionality for abstract methods, and invoke these methods under main by providing dynamic inputs.*/

import java.util.Scanner;
interface I1{
	Scanner sc=new Scanner(System.in);
	void m1(int a);
	void m2(float b);
}
class A implements I1{
	public void m1(int a){
		System.out.println("m1");
	}
	public void m2(float b){
		System.out.println("m2");
	}
	public static void main(String[] args){
		A obj=new A();
		obj.m1(sc.nextInt());
		obj.m2(sc.nextFloat());
	}
}
/*
output
12
m1
4.36
m2 */


















