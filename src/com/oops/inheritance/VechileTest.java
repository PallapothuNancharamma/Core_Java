package com.oops.inheritance;
class Vechile{
	int speed=50;
	void display() {
		System.out.println("vechile class method displayed"+speed);
	}
}

class Car extends Vechile{
	int speed=100;
	@Override
	void display() {
		System.out.println("Car class method displayed:"+speed);
	}
	
}
public class VechileTest {

	public static void main(String[] args) {
		System.out.println("main method");
		Vechile v=new Car();
		v.display();
		System.out.println(v.speed);
	}

}
