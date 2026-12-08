package oops.classexecutionflow;

public class A 
{
	// static Block---1
	static 
	{
		System.out.println("1. Static Block--1");
	}
	static 
	{
		System.out.println("1. Static Block--2");
	}
	
	// Instance Block
	{
		System.out.println("4. Instance Block--1");
	}
	{
		System.out.println("4. Instance Block--2");
	}

	// Default Constructor
	A()
	{
		System.out.println("5. Default Constructor");
	}
	// Para Constructor
	A(int no)
	{
		System.out.println("5. Para Constructor");
	}
	
	static void testStatic() 
	{
		System.out.println("3. Static Method--testStatic()");
	}
	
	void testNonStatic() 
	{
		System.out.println("6. NonStatic Method--testNonStatic()");
	}
	
	public static void main(String[] args) 
	{
		System.out.println("2. START : Main Method");
		
		A.testStatic();
		
		A obj1 = new A();
		
		A obj2 = new A(100);
		
		obj1.testNonStatic();
		obj2.testNonStatic();
		
		System.out.println("2. ExiT: Main Method");
	}
}
