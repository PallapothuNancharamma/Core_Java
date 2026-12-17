package com.oops.inheritance;

class Device1 {
	private String brand;
	private int price;
	public void setBrand(String brand) {
		this.brand=brand;
	}
	public String getBrand() {
		return brand;
	}
	public void setPrice(int price) {
		this.price=price;
	}
	public int getPrice() {
		return price;
	}
	public void getDetails() {
		System.out.println("brand: "+brand);
		System.out.println("price: "+price);
	}

}
class Laptop extends Device1{
	String ram;
	String processor;
	Laptop(String ram,String processor){
		this.ram=ram;
		this.processor=processor;
	}
	@Override
	public void getDetails() {
		System.out.println("brand: "+getBrand());
		System.out.println("price: "+getPrice());
		System.out.println("ram: "+ram);
		System.out.println("processor: "+processor);
		
		
	}
	void runIde() {
		System.out.println("the code is running");
	}
	void compileCode() {
		System.out.println("code is compiling....");
	}
	
}

class Phone extends Device1{
	String camera;
	String battery;
	Phone(String camera,String battery){
		this.camera=camera;
		this.battery=battery;
	}
	@Override
	public void getDetails() {
		System.out.println("brand: "+getBrand());
		System.out.println("price: "+getPrice());
		System.out.println("camera: "+camera);
		System.out.println("battery: "+battery);
		
	}
	void makeCall() {
		System.out.println("call is making");
	}
	void takePhoto() {
		System.out.println("photo is taking....");
	}
	
}
class Device{
	public static void main(String[] args) {
		Laptop l=new Laptop("16GB","i5");
		l.setBrand("Dell");
		l.setPrice(50000);
		l.getDetails();
		l.runIde();
		l.compileCode();
		System.out.println("***********************************");
		Phone p=new Phone("50MP","50000mAh");
		p.setBrand("Vivo");
		p.setPrice(15000);
		p.getDetails();
		p.makeCall();
		p.takePhoto();
		
		
		
		
		
		
		
	}
}









