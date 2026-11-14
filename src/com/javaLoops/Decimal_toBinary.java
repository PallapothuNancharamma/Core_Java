package com.javaLoops;

import java.util.Scanner;

public class Decimal_toBinary {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number");
		int n=s.nextInt();
		String str="";
		int rem=0;
		int bin=0;
		int temp=n;
		while(n>0) {
			rem=n%2;
			n=n/2;
			str=rem+str ;
		}
		System.out.println("the binary number of "+temp+" is "+str);

	}

}
