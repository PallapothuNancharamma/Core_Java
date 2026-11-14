package com.javaLoops;

import java.util.Scanner;

public class Sky_Numbers {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number");
		int n=s.nextInt();
		int rem=0;
		int sum=0;
		int product=1;
		while(n>0) {
			rem=n%10;
			sum=sum+rem;
			product=product*rem;
			n=n/10;
		}
		if(sum==product) {
			System.out.println("given number is a sky number");
		}
		else {
			System.out.println("given number is not a sky number");
		}
	}

}
