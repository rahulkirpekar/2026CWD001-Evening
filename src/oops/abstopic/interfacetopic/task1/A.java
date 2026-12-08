package oops.abstopic.interfacetopic.task1;

public interface A 
{
	// 1. Data Members(public static final)---constant variables
	int NO1 = 100;// public static final
	public int NO2 = 200;// static final
	static int NO3 = 300;// public final
	final int NO4 = 400;// public static
	public static final int NO5 = 500;

	// 2. Member function
//		1. abstract method(public abstract)
	
	void test1();// public abstract
	public void test2();// abstract
	abstract void test3();// public 
	public abstract void test4();
	void test5();// public abstract
	
	
//		2. Non-abstract method(static(8),default(8),private(9))

	static void test6() 
	{
		System.out.println("A : static--test6()");
	}
	default void test7() 
	{
		System.out.println("A : default--test7()");
		test8();
	}
	private void test8() 
	{
		System.out.println("A : private--test8()");
	}
}
