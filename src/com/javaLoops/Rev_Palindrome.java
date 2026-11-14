package com.javaLoops;

import java.util.Scanner;

public class Rev_Palindrome {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the nmber:");
		int n=s.nextInt();
		int temp=n;
		int r=0;
		int rev=0;
		while(n>0) {
			r=n%10;
			n=n/10;
			rev=rev*10+r;
			
			
		}
		System.out.println("reverse of a number is: "+rev);
		if(temp==rev) {
			System.out.println("the given number is a palindrome");
		}
		else {
			System.out.println("the given number is not a palindrome");


		}


	}

}
