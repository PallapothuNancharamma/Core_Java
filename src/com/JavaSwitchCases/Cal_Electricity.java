package com.JavaSwitchCases;

import java.util.Scanner;

public class Cal_Electricity {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int charge=1;
		int units=1;
		int rate_per_unit=0;
		String cate;
		System.out.println("enter the category:");
		cate=s.next();
		s.hasNextLine();
		switch(cate) {
		case "domestic"->{
			System.out.println("enter the no.of units:");
			units=s.nextInt();
			if(units<=100) {
			charge=2*units;
			rate_per_unit=2;
			}
			else if(units>100) {
				charge=units*3;
				rate_per_unit=3;
			}
			
			}
		case "commercial"->{
			System.out.println("enter the no.of units:");
			units=s.nextInt();
			if(units<=100) {
				charge=4*units;
				rate_per_unit=4;
			}
			else if(units>100 && units<=300) {
				charge=units*6;
				rate_per_unit=6;
			}
			else if(units>300) {
				charge=units*8;
				rate_per_unit=8;
			}
			
		}
		
		
		}
		System.out.println("connection type:"+cate);
		System.out.println("units consumed:"+units);
		System.out.println("Rate per units:"+rate_per_unit);
		System.out.println("total electricity bill:"+charge);
		
		

	}

}
