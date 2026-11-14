package com.javaintroduction;

public class Student1 {
	static String collage_Name="SVIET";
	static int no;
	static String name;
	static int marks;
	static {
		System.out.println("collage name :"+collage_Name);
	}
	{
		System.out.println("\nStudent object created");
	}
	void display()
	{
		System.out.println("the first student no :"+no);
		System.out.println("the first student name :"+name);
		System.out.println("the first student marks :"+marks);
	  
	}
	public static void main(String[] args) {
		
		Student1 obj=new Student1();
		Student1. no=1;
		Student1. name="abhi";
		Student1.marks=89;
		obj.display();
		
		Student1 obj1=new Student1();
		Student1. no=2;
		Student1. name="sita";
		Student1.marks=90;
		obj1.display();
		
	}

}
