package oops.abstopic.aclass.task1;

// Abstract class -- Abstraction[0% to 100%]
public abstract	class A 
{
	// 1. Data Member
	int no;
	
	// 2. Default Constructor
	A()
	{
		System.out.println("A : Default Constructor");
		no = 10;
	}
	A(int no)
	{
		System.out.println("A : ONE ARG PARA Constructor");
		this.no = no;
	}
	
	// 3. Member function
	
	// 1. Abstract Methods
	
	public abstract void test1();
	public abstract void test2();
	public abstract void test3();
	public abstract void test4();
	public abstract void test5();	
	
	// 2. Non-Abstract Method
	public void test6() 
	{
		System.out.println("A : test6()");
	}
	public void test7() 
	{
		System.out.println("A : test7()");
	}
}
