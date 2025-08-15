/*Create a java application where we have one class its contains one non static variable and one non static method having parameters and return type inside these classes. We have another class having two non static variables and one non static method. Invoke all these properties under the main method of separate class.*/

/*
import java.util.Scanner;
class A{
	static Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	float m1(String b){
		System.out.println("m1");
		return sc.nextFloat();
	}
	class B{
		String x=sc.next();
		float y=sc.nextFloat();
		String m2(boolean c){
			System.out.println("m2");
			return sc.next();
		}
	}
}
class Test{
	public static void main(String[] args){
		A obj1=new A();
		A.B obj2=obj1.new B();
		System.out.println(obj1.a);
		obj1.m1(A.sc.next());
		System.out.println(obj2.x);
		System.out.println(obj2.y);
		obj2.m2(A.sc.nextBoolean());
	} 
} */

/* output
12
kjhg
4.366
12
heloo
m1
5.36
kjhg
4.366
true
m2
heloo */


/*create java application where we have one class that contains one variable and one method with parameter and return type, inside this class, we have two inner classes, which contain one method with parameter and return type and one parameterized constructor individually, these methods have to access the outer class variable and then we need to invoke all these methods under main by providing dynamic inputs*/

import java.util.Scanner;
class A{
	static Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	int m1(float b){
		System.out.println("m1");
		return sc.nextInt();
	}	
	class B{
		String m2(boolean c){
			System.out.println("m2");
			return sc.next();
		}	
		B(String x){
			System.out.print("para B");
		}
	}
	class C{
		Boolean m3(float d){
			System.out.println("m3");
			return sc.nextBoolean();
		}	
		C(Byte y){
			System.out.print("para C");
		}
	}
}
class Test{
	public static void main(String[] args){
		A obj1=new A();
		A.B obj2=obj1.new B(A.sc.next());
		A.C obj3=obj1.new C(A.sc.nextByte());
		System.out.println(obj1.a);
		obj1.m1(A.sc.nextFloat());
		obj2.m2(A.sc.nextBoolean());
		obj3.m3(A.sc.nextFloat());
	}
}
/*
output
45
hello
para B4
para C45
3.33
m1
10
true
m2
kkokk
78.999
m3
true  */
















