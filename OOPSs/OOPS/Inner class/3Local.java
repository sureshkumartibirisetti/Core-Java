/*create a java application where we have one class that contains one method with parameter and return type, inside this method we have one inner class which contains two methods with parameters and return types then invoke all these methods by providing Dynamic inputs*/
/*
import java.util.Scanner;
class B1
{
	static Scanner sc=new Scanner(System.in);
	boolean m1(int a)
	{
		class LIC1
		{
			int m2(String s)
			{
				System.out.println(s);
				return sc.nextInt();
			}
			float m3(int b)
			{
				System.out.println(b);
				return sc.nextFloat();
			}
		}
		LIC1 obj=new LIC1();
		obj.m2(sc.next());
		obj.m3(sc.nextInt());
		return sc.nextBoolean();
	}
	public static void main(String[] args)
	{
		B1 obj1=new B1();
		System.out.println(obj1.m1(sc.nextInt()));
	}
}
*/

/*
output
12
hello
hello
4
10
10
14.3
true
true */


/*create a java application where we have one class, it contains one method with parameter and return type, inside this class we have another class it contains one more method with parameter and return type, inside this method we have two inner classes with respect to individual methods with parameters and return types. then invoke all these methods under the main method by providing dynamic inputs*/

import java.util.Scanner;
class A
{
	static Scanner sc=new Scanner(System.in);
	boolean m1(int a)
	{
		class C1
		{
			int m2(String b)
			{
				class C2
				{
					float m3(String c)
					{
						System.out.println("m3");
						return sc.nextFloat();

					}
				}
				class C3
				{
					int m4(boolean d)
					{
						System.out.println("m4");
						return sc.nextInt();
				
					}
				}
				C2 obj2=new C2();
				C3 obj3=new C3();
				obj2.m3(sc.next());
				obj3.m4(sc.nextBoolean());
				return sc.nextInt();
				
			}
		}
		C1 obj1=new C1();
		obj1.m2(sc.next());
		return sc.nextBoolean();

	}
}
class Test{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		A obj=new A();
		System.out.println(obj.m1(sc.nextInt()));
	}

}

/*
output
122
hello
m3hiii
m3
12
true
m4
4
143
true
true  */













