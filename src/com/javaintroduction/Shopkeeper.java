package com.javaintroduction;

public class Shopkeeper {
	static int chocolate=15;
	static int cookie=10;
	static int  total_amount=450;
	
	
	static  int chocolates_cookies()
	{
		int a=chocolate*10+cookie*5;
		total_amount-=a;
		return total_amount;
	}

	public static void main(String[] args) {
		System.out.println("the balance amount is: "+Shopkeeper.chocolates_cookies());

	}

}
