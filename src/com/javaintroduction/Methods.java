package com.javaintroduction;

public class Methods {
	 static Methods obj=new Methods();
	
	static void staticmethod1()
	{
		System.out.println("Static first method called");
	}
	
	static void staticmethod2()
	{
		System.out.println("Static second method called");
	}

	static void staticmethod3()
	{
		System.out.println("Static third method called");
	}
	
	void instancemethod1()
	{
		System.out.println("Instance first method called");
	}
	
	void instancemethod2()
	{
		System.out.println("Instance second method called");
	}
	static 
	{
		staticmethod1();
		staticmethod2();
		staticmethod3();
		obj.instancemethod1();
		obj.instancemethod2();
		}
	
	public static void main(String[] args) {
		
	}

}
