package com.javaLoops;

import java.util.Scanner;

public class Binary_To_Decimal {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		long rem=0;
		long decimal=0;
		int i=0;
		
		System.out.println("enter a binary value:");
		long binary=s.nextLong();
		long temp=binary;
		while(binary>0) {
			rem=binary%10;
			binary=binary/10;
			decimal+=rem*Math.pow(2, i);
			i++;
		}
		
		System.out.println("the decimal number of "+temp+ " number is "+decimal);

	}

}
