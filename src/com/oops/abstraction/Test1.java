package com.oops.abstraction;
class Animal{
	protected String name;
	protected int age;
	static String breed="parent";
     Animal(String name,int age){
		System.out.println("parent constructor");
		this.name=name;
		this.age=age;
	}
	 void setName(String name) {
		this.name=name;
		System.out.println("Parent class setName Method");
	}
	String getName() {
		System.out.println("Parent class getName Method");
		return name;
	}
	void setAge(int age) {
		this.age=age;
		System.out.println("Parent class setAge Method");
	}
	int getAge() {
		System.out.println("Parent class setAge Method");
		return age;
	}
	
}
class Dog extends Animal{
	String breed="child";
	 Dog(String name,int age){
		super(name,age);
		System.out.println("child constructor");
		
	}
	
	@Override
	void setAge(int age) {
		this.age=age;
		System.out.println("child class setAge Method");
	}
	@Override
	int getAge() {
		System.out.println("child class getAge Method");
		return age;
	}
	
}

public class Test1 {

	public static void main(String[] args) {
		Dog d=new Dog("puppy",10);
		Animal a=new Animal("sweety",20);
		
		//upcasting 
		//Animal da=new Dog("puppy",10);
		//accessing the methods by using Dog object and parent reference we can access the child class methods.
		a.setAge(10);
		a.getAge();
		
		System.out.println(a.breed);
	}

}
