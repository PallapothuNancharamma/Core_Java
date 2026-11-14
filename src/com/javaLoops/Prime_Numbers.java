package com.javaLoops;

import java.util.Scanner;
public class Prime_Numbers {

	static boolean isprime(int n) {
		boolean status=true;
		if(n==0 ||n==1) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				status=false;
				break;
			}
		}
		return status;
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int count=0;
		System.out.println("enter a number:");
		int n=s.nextInt();
		for(int i=1;i<=n;i++) {
			if(isprime(i)) {
				count++;
				System.out.println(i+" -> "+count);

			}	
		}

	}

}
