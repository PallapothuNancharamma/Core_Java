package com.javaLoops;

import java.util.Scanner;

public class Authomorphic1_Num {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter n");
		int n=s.nextInt();
		int rem=0;
		int count=0;
		
		int n1=n;
		while(n>0) {
			n=n/10;
			count++;
			
		}
		int sqr=n1*n1;
		if(count==1) {
			count*=10;
			if(sqr%count==n1) {
				System.out.println("automorphic number");
			}
			else {
				System.out.println("not automorphic");
			}
		}
			if(count==2) {
				count*=100;
				if(sqr%count==n1) {
					System.out.println("automorphic number");
				}
				else {
					System.out.println("not automorphic");
				}
			}
				if(count==3) {
					count*=100;
					if(sqr%count==n1) {
						System.out.println("automorphic number");
					}
					else {
						System.out.println("not automorphic");
					}
			}
				
	}

}
