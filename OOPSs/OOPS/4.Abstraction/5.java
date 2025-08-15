/* Create a java application where we have one abstract class, which contains one parameterized constructor, one defined method, and two abstract methods, we also have one concrete class which contains one defined method and one parameterized constructor, then inherit both these classes into another concrete class to provide functionality for abstract methods and invoke all the properties under main method by providing dynamic inputs.*/


import java.util.Scanner;
abstract class Ac1{
	static Scanner sc=new Scanner(System.in);
	abstract int m1(float a);
	abstract String m2(int b);
	float m3(double z){
		System.out.println("m3");
		return sc.nextFloat();
	}
	Ac1(Boolean c){
		System.out.println("para Ac1");
		System.out.println(c);
	}
}
class Cc1 extends Ac1{
	int m1(float a){
		System.out.println("m1");
		return sc.nextInt();
	}
	String m2(int b){
		System.out.println("m2");
		return sc.next();
	}
	float m4(char d){
		System.out.println("m4");
		return sc.nextFloat();
	}
	Cc1(byte x){
		super(sc.nextBoolean());
		System.out.println("para Cc1");
	}
}
class Cc2 extends Cc1{
	Cc2(){
		
		super(sc.nextByte());
		System.out.println("para Cc2");
	}
	public static void main(String[] args){
		Cc2 obj=new Cc2();
		obj.m1(sc.nextFloat());
		obj.m2(sc.nextInt());
		obj.m3(sc.nextDouble());
		obj.m4(sc.next().charAt(0));
		
		
	}
}

/*
output

1
true
para Ac1
true
para Cc1
para Cc2
12.36
m1
7
55
m2
hello
784521
m3
48.99
hoo
m4
236.31  */