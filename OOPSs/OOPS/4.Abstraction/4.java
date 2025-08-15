import java.util.Scanner;
abstract class Ac1
{
	static Scanner sc=new Scanner(System.in);
	abstract int m1(float a);
	abstract float m2(String b);
	Boolean m3(int c)
	{
		System.out.println("m3");
		System.out.println(c);
		return sc.nextBoolean();

	}
}
class Cc1 extends Ac1{
	int m1(float a){
		System.out.println("m1");
		System.out.println(a);
		return sc.nextInt();
	}
	float m2(String b){
		System.out.println("m2");
		System.out.println(b);
		return sc.nextFloat();
	}
	static char m4(boolean d){
		System.out.println("m4");
		System.out.println(d);
		return sc.next().charAt(0);
	}
}
abstract class Ac2 extends Cc1{
	abstract boolean m5(int x);
	String m6(float y){
		System.out.println("m6");
		return sc.next();
	}
	Ac2(double z){
		System.out.println("para Ac2");
		System.out.println(z);
	}
} 
class Cc2 extends Ac2{
	boolean m5(int z){
		System.out.println("m5");
		return sc.nextBoolean();
	}
	Cc2(float f){
		super(sc.nextDouble());
		System.out.println("para Cc2");
	}
	public static void main(String[] args){
		Cc2 obj=new Cc2(sc.nextFloat());
		obj.m1(sc.nextFloat());
		obj.m2(sc.next());
		obj.m3(sc.nextInt());
		obj.m4(sc.nextBoolean());
		obj.m5(sc.nextInt());
		obj.m6(sc.nextFloat());
	}
}

/*
output
145.6
147852369
para Ac2
1.47852369E8
para Cc2
78.9
m1
78.9
4
gowthami
m2
gowthami
14.3
10
m3
10
true
true
m4
true
love
18
m5
true
24.00
m6
perfect  */