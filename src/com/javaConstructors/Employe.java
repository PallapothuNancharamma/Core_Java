package com.javaConstructors;

public class Employe {
	int id;
	String name;
	int salary;
	Employe(int id,String name,int salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public static void main(String[] args) {
		Employe o1=new Employe(1,"abhi",200000);
		o1.display();

	}
	void display() {
		System.out.print("10% of bonus is");
		int bonus=salary/10;
		int sal;
		sal=salary+bonus;
		System.out.println("total salary after bonus is: "+sal);
		System.out.println("employe id:"+id);
		System.out.println("enploye name:"+name);
		System.out.println("emp salary:"+salary);
	}

}
