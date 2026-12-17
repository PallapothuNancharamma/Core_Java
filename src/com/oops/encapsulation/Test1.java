package com.oops.encapsulation;

import java.util.Scanner;

public class Test1 {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the employee name:");
		String name=s.next();
		System.out.println("enter employee id:");
		int id=s.nextInt();
		System.out.println("enter employee salary:");
		int salary=s.nextInt();
		System.out.println("enter the Password:");
		String password=s.next();
		Employee emp=new Employee(name,id,salary,password);
		System.out.println(emp.get_Name());
		System.out.println(emp.get_id());
		System.out.println(emp.get_Salary());
		System.out.println(emp.get_Password());
		
	}

}
