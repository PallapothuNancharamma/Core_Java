package com.javaLoops;

import java.util.Scanner;

public class Perfect_Num {
	static  int perfect_num(int n) {
		int sum=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum+=i;
			}
			
		}
		return sum;
		
	}

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the number:");
		int n=s.nextInt();
		int sum=perfect_num(n);
		if(sum==n) {
			System.out.println(n+" is a perfect number");
		}
		else {
			System.out.println(n+" is not a prime number");
		}

	}

}
