package com.javaConstructors;

public class Par_Constructors {
	String brand;
	String model;
	int price;
	Par_Constructors(String brand,String model,int price){
		this.brand=brand;
		this.model=model;
		this.price=price;
		
	}
	

	public static void main(String[] args) {
		Par_Constructors s1=new Par_Constructors("Splendor Plus"," Hero MotoCorp",77780);
		s1.details();
		Par_Constructors s2=new Par_Constructors("Shine 125"," Honda",83422);
		s2.details();
		Par_Constructors s3=new Par_Constructors("Raider 125","TVS" ,86939);
		s3.details();

	}
	void details() {
		System.out.println("brand: "+brand);
		System.out.println("model: "+model);
		System.out.println("price: "+price);
	}

}
