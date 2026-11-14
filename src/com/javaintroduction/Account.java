package com.javaintroduction;

public class Account {
	int Accno;
	String name;
	int salary;
	static int accountNoGenerater=0;
	{
		accountNoGenerater++;
		Accno=accountNoGenerater;
	}

	public static void main(String[] args) {
		
		Account a=new Account();
		a.name="abhi";
		a.salary=40000;
		System.out.println("Account number is: "+a.Accno);
		System.out.println("Accountholder name is: "+a.name);
		System.out.println("Account salary is: "+a.salary);

	}

}
