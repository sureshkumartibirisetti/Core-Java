 /* create a java application where we have 3 interfaces it contains 2 asbtract methods each. inherit these 3 interfaces into one concrete class and provide funcionality for all the abstract methods. invoke all the methods under main method by creating objects by performing upcasting. */

import java.util.Scanner;
interface I1{
	static Scanner sc=new Scanner(System.in);
	int m1();
	float m2();
}
interface I2 {
	String m3();
	Boolean m4();
}
interface I3 {
	char m5();
	double m6();
}
class Cc1 implements I1,I2,I3{
	public int m1(){
		System.out.println("m1");
		return sc.nextInt();
	}
	public float m2(){
		System.out.println("m2");
		return sc.nextFloat();
	}
	public String m3(){
		System.out.println("m3");
		return sc.next();
	}
	public Boolean m4(){
		System.out.println("m4");
		return sc.nextBoolean();
	}
	public char m5(){
		System.out.println("m5");
		return sc.next().charAt(0);
	}
	public double m6(){
		System.out.println("m6");
		return sc.nextDouble();
	}
	public static void main(String[] args){
		//String s=sc.next();
		I1 obj1 =new Cc1();
		I2 obj2 =new Cc1();
		I3 obj3 =new Cc1();
		obj1.m1();
		obj1.m2();
		obj2.m3();
		obj2.m4();
		obj3.m5();
		obj3.m6();
	}
}