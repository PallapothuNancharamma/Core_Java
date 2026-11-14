package com.JavaSwitchCases;

import java.util.Scanner;

public class Category {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int qty;
		int total_price=0;
		String result;
		System.out.println("enter the category:");
		String cate=s.next();
		do {
			switch(cate) {
			
			case "fruits"->{
				System.out.println("enter the fruit item");
				String name=s.next();
				switch(name) {
				case "orange"->{
					System.out.println("orange price is 50 rupees");
					System.out.println("enter no.of kgs:");
					qty=s.nextInt();
					total_price=total_price+(qty*50);
					
					
				}
				
				case "apple"->{
					System.out.println("Apple price is 100 rupees:");
					System.out.println("enter no.of kgs");
					qty=s.nextInt();
					total_price=total_price+(qty*100);
				}
				
					
				}
				
			}
		
			
			}
			
			System.out.println("do you want to continue");
			result=s.next();
			
		}
		while(result.equalsIgnoreCase("y"));
		
		System.out.println("total price "+total_price);
	}

}
