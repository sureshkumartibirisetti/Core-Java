/* create java application where we have one class, it contains one method with parameter and return type, inside this class, we have another class that is static, here also we have one method with parameter and return type then invoke these two methods under the main by providing dynamic inputs. */

/*
import java.util.Scanner;
class A{
	static Scanner sc=new Scanner(System.in);
	static int m1(Boolean a){
		System.out.println("m1");
		return sc.nextInt();
	}
	static class B{
		String m2(float b){
			System.out.println("m2");
			return sc.next();
		}
	}
}
class Test{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		A.B obj=new A.B();
		A.m1(sc.nextBoolean());
		obj.m2(sc.nextFloat());
	}
}
*/
/*output

true
m1
45
1.000
m2
heloo */


/*Create a java application where we have one class it contains one non static variable and one non static method having parameter and return type. Inside this class we have two inner classes, one is static and one is member. Each class containing 2 non static methods having parameters and return types respectively. Invoke all the properties under main method of seperate class like test by providing dynamic inputs*/


import java.util.Scanner;
class A{
	static Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	boolean m1(float b){
		System.out.println("m1");
		return sc.nextBoolean();
	}
	static class B{
		String m2(int c){
			System.out.println("m2");
			return sc.next();
		}
		Double m3(String d){
			System.out.println("m3");
			return sc.nextDouble();
		}
			}
	class C{
		Byte m4(int e){
			System.out.println("m4");
			return sc.nextByte();
		}
		Double m5(String f){
			System.out.println("m5");
			return sc.nextDouble();
		}
	}
}
class Test{

	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		A obj1=new A();
		A.B obj2=new A.B();
		A.C obj3=obj1.new C();
		System.out.println(obj1.a);
		obj1.m1(sc.nextFloat());
		obj2.m2(sc.nextInt());
		obj2.m3(sc.next());
		obj3.m4(sc.nextInt());
		obj3.m5(sc.next());
				
	}
}

/*output

444
444
4.21
m1
true
223
m2
hello
core
m3
4158963.3256
100
m4
4
java
m5
856974.02154  */







