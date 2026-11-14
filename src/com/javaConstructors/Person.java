package com.javaConstructors;

public class Person {
	
	String name;
	int age;
	Person(String name,int age){
		this.name=name;
		this.age=age;
		
	}
}
	class Employee extends Person{
		String company;
		int salary;
		Employee(String name,int age,String company,int salary){
			super(name,age);
			this.company=company;
			this.salary=salary;
		}
	

	public static void main(String[] args) {
		Employee o1=new Employee("abhi",22,"Google",2000000);
		o1.employeeInfo();
		Employee o2=new Employee("pandu",21,"Wipro",20000000);
		o2.employeeInfo();
		
	}
	void employeeInfo() {
		System.out.println("employee name: "+super.name);
		System.out.println("employee id: "+super.age);
		System.out.println("employee company name: "+this.company);
		System.out.println("employee name: "+this.salary);
	}

	}


