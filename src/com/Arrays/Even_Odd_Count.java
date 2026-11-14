package com.Arrays;

import java.util.Scanner;

public class Even_Odd_Count {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter array size: ");
		int n=s.nextInt();
		int counteven=0;
		int countodd=0;
		int a[]=new int[n];
		System.out.println("enter array elements: ");
		for( int i=0;i<n;i++) {
			a[i]=s.nextInt();
		}
		for(int e:a) {
			if(e%2==0) {
				counteven++;
			}
			else {
				countodd++;
			}
		}
		System.out.println("the count of even numbers in given array is: "+counteven);
		System.out.println("the count of odd numbers in given array is: "+countodd);


	}

}
