package oops.abstopic.interfacetopic.task1;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		// Runtime Polymorphism
		
		B obj = new C();
		
		obj.test1();
		obj.test2();
		obj.test3();
		obj.test4();
		obj.test5();
		
		A.test6();
		
		obj.test7();
		
		obj.test9();//C.E
		obj.test10();//C.E
		
	}
}
