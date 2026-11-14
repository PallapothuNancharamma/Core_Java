package com.Arrays;

import java.util.Scanner;

public class Pos_Neg_Num {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter  array size: ");
		int n=s.nextInt();
		int count_pos=0;
		int count_neg=0;
		int a[]=new int[n];
		System.out.println("enter array elements:");
		for(int i=0;i<n;i++) {
			a[i]=s.nextInt();
		}
		for(int e:a) {
			if(e<0) {
				count_neg++;
			}
			else {
				count_pos++;
			}
		}
		System.out.println("positive numbers in given array is "+count_pos);
		System.out.println("Negative numbers in given array is "+count_neg);


	}

}
