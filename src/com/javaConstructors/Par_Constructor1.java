package com.javaConstructors;

public class Par_Constructor1 {
	int id;
	String p_name;
	int qty;
	int price;
	Par_Constructor1(int id,String p_name,int qty,int price){
		this.id=id;
		this.p_name=p_name;
		this.qty=qty;
		this.price=price;
		
	}

	public static void main(String[] args) {
		Par_Constructor1 s1=new Par_Constructor1(1,"laptop",10,40000);
		s1.details();
		Par_Constructor1 s2=new Par_Constructor1(2,"phone",120,20000);
		s2.details();
		Par_Constructor1 s3=new Par_Constructor1(3,"bike",10,90000);
		s3.details();
		

	}
	void details() {
		System.out.println("product id: "+id);
		System.out.println("product name: "+p_name);
		System.out.println("product qty: "+qty);
		System.out.println("product price: "+price);
		System.out.println("****************************");
	}

}
