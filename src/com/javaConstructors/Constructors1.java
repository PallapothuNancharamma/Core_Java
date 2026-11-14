package com.javaConstructors;

public class Constructors1 {
	int id;
	String name;
	int marks;
	Constructors1(){
		
	}

	public static void main(String[] args) {
		Constructors1 o=new Constructors1();
		o.details();
		

	}
	void details() {
		System.out.println("id: "+id);
		System.out.println("name: "+name);
		System.out.println("marks: "+marks);
	}

}
