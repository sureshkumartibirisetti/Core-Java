/* Create a Java application where we have three interfaces with one abstract method each, inherit these interfaces at a time into 
an abstract class where we have one parameterized constructor, one defined method and one abstract method, then inherit this abstract
 class into three different concrete classes where we need to provide functionality for all abstract methods. We also have a separate 
 class test, where we have one static method named display with abstract class object as parameter and returns any interface. Invoke 
 this method under main method by providing appropriate object input as parameter as per the user choice. Provide dynamic inputs. */


import java.util.Scanner;
interface I1{
	static Scanner sc=new Scanner(System.in);
	int m1();	
}
interface I2 {
	String m2();

}
interface I3 {
	double m3();
}
abstract class Ac1 implements I1,I2,I3{
	Ac1(Boolean a){
		System.out.println("para Ac1");
	}
	abstract int m4();
	void m5(){
		System.out.println("m5");
	}
}
class Cc1 extends Ac1{
	public int m1(){
		System.out.println("m1 in Cc1");
		return sc.nextInt();
	}
	public String m2(){
		System.out.println("m2 in Cc1");
		return sc.next();
	}
	public double m3(){
		System.out.println("m3 in Cc1");
		return sc.nextDouble();
	}
	int m4(){
		System.out.println("m4 in Cc1");
		return sc.nextInt();
	}
	Cc1(){
		super(sc.nextBoolean());
		System.out.println("defaulat Cc1");
	}
}
class Cc2 extends Ac1{
	public int m1(){
		System.out.println("m1 in Cc2");
		return sc.nextInt();
	}
	public String m2(){
		System.out.println("m2 in Cc2");
		return sc.next();
	}
	public double m3(){
		System.out.println("m3 in Cc2");
		return sc.nextDouble();
	}
	int m4(){
		System.out.println("m4 in Cc2");
		return sc.nextInt();
	}
	Cc2(){
		super(sc.nextBoolean());
		System.out.println("default Cc2");
	}

}
class Cc3 extends Ac1{
	public int m1(){
		System.out.println("m1 in Cc3");
		return sc.nextInt();
	}
	public String m2(){
		System.out.println("m2 in Cc3");
		return sc.next();
	}
	public double m3(){
		System.out.println("m3 in Cc3");
		return sc.nextDouble();
	}
	int m4(){
		System.out.println("m4 in Cc3");
		return sc.nextInt();
	}
	Cc3(){
		super(sc.nextBoolean());
		System.out.println("default Cc3");
	}
}
class Test{
	static Scanner sc=new Scanner(System.in);
	static I1 display(Ac1 obj){
		obj.m1();
		obj.m2();
		obj.m3();
		obj.m4();
		obj.m5();
		return obj;
		
	}
	public static void main(String[] args){
		Test obj1=new Test();
		int n=sc.nextInt();
		if(n==1){
			obj1.display(new Cc1());
		}
		else if(n==2){
			obj1.display(new Cc2());
		}
		else{
			obj1.display(new Cc3());
		}
	}
}
/* 
output
2
true
para Ac1
default Cc2
m1 in Cc2
1
m2 in Cc2
hello
m3 in Cc2
7412563.369
m4 in Cc2
54
m5 */









