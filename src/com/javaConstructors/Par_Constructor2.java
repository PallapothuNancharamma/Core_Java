package com.javaConstructors;

public class Par_Constructor2 {
	int id;
	String name;
	long balance;
	Par_Constructor2(){
		id=1;
		name="abhi";
		balance=2000000;
		
	}
	Par_Constructor2(int id,String name){
		this.id=id;
		this.name=name;
		balance=1000000000;
	}
	Par_Constructor2(int id,String name,int balance){
		this.id=id;
		this.name=name;
		this.balance=balance;
	}

	public static void main(String[] args) {
		Par_Constructor2 s1=new Par_Constructor2();
		s1.details();
		Par_Constructor2 s2=new Par_Constructor2(2,"nanna");
		s2.details();
		Par_Constructor2 s3=new Par_Constructor2(3,"amma",40000000);
		s3.details();

	}
	void details() {
		System.out.println("id: "+id);
		System.out.println("name: "+name);
		System.out.println("balance: "+balance);
	}

}
