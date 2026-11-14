package com.javaConstructors;

public class Constructor_Chaining {
	int id;
	String name;
	String course;
	Constructor_Chaining(){
		this(1,"Abhi");
	}
	Constructor_Chaining (int id,String name){
		
		this(id,name ,"cse");
		this.id=id;
		this.name=name;
	}
	Constructor_Chaining(int id,String name,String course){
		this.id=id;
		this.name=name;
		this.course=course;
	}

	public static void main(String[] args) {
		Constructor_Chaining  o1=new Constructor_Chaining ();
		o1.details();
		Constructor_Chaining  o2=new Constructor_Chaining (2,"amma");
		o2.details();
		Constructor_Chaining  o3=new Constructor_Chaining (2,"nanna","IIIt");
		o3.details();

	}
	void details() {
		System.out.println("id: "+id);
		System.out.println("name: "+name);
		System.out.println("course: "+course);
		System.out.println("*************************************");
	}
}
