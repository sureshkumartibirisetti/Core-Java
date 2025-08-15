import java.util.Scanner;
abstract class Ac1{
	static Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	abstract void m1();
	void m2(){
		System.out.println("m2");
	}
}
class Cc1 extends Ac1{
	String s=sc.next();
	void m1(){
		System.out.println("m1");
	}
	public static void main(String[] args){
		Ac1 obj=new Cc1();
		obj.m2();
		Cc1 obj1=(Cc1)obj;
		obj.m1();
	}
}