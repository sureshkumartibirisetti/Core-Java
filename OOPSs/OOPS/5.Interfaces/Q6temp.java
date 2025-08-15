/* Create a java application where we have two interfaces with respect to individual abstract methods, one abstract class which contains one parameterized constructor, one defined method, and one abstract method, we also have one concrete class which contains one defined method, then inherit all the templates into one concrete class to provide functionality for abstract methods and invoke all the methods under main by providing dynamic inputs. */

import java.util.Scanner;
interface I1{
	static Scanner sc=new Scanner(System.in);
	int m1();
}
interface I2 {
	Boolean m2();
}
abstract class Ac1{
	
}