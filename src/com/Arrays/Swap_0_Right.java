package com.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Swap_0_Right {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the array size:");
		int n=s.nextInt();
		System.out.println("enter array elements with szero's and one's:");
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=s.nextInt();
		}
		int index=0;
		
		for(int i=0;i<n;i++) {
			if(a[i]!=0) {
				a[index]=a[i];
				index++;
			}
			
		}
		while(index<n) {
			a[index]=0;
			index++;
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
		
	}

}
