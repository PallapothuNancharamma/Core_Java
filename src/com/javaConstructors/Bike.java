package com.javaConstructors;
class vehicle{
	String vehicle_name;
	String vehicle_no;
	vehicle(String vehicle_name,String vehicle_no){
		this.vehicle_name=vehicle_name;
		this.vehicle_no=vehicle_no;
	}
}

public class Bike extends vehicle{
	String bike_type;
	int price;
	Bike(String vehicle_name,String vehicle_no,String bike_type,int price){
		super(vehicle_name,vehicle_no);
		this.bike_type=bike_type;
		this.price=price;
	}
	

	public static void main(String[] args) {
		Bike o1=new Bike("Royal Enfield", "AP39AB1234"," Cruiser", 250000);
		o1.bikeInfo();
		Bike o2=new Bike("Honda", "AP39CD5678","Commuter", 100000);
		o2.bikeInfo();
		
	}
	void bikeInfo() {
		System.out.println("vechile name: "+super.vehicle_name);
		System.out.println("vechile no: "+super.vehicle_no);
		System.out.println("bike type: "+this.bike_type);
		System.out.println("bike price: "+this.price);


	}

}
