package oops.abstopic.aclass.task1;

public class B extends A
{
	B()
	{
		System.out.println("B : Default Constructor");
	}
	public void test1() 
	{
		System.out.println("B : test1()");
	}

	public void test2() 
	{
		System.out.println("B : test2()");
	}

	public void test3() 
	{
		System.out.println("B : test3()");
	}

	public void test4() 
	{
		System.out.println("B : test4()");
	}

	public void test5() 
	{
		System.out.println("B : test5()");
	}	
	
	public static void main(String[] args) 
	{
		B obj = new B();
		obj.test1();
		obj.test2();
		obj.test3();
		obj.test4();
		obj.test5();
	}
}
