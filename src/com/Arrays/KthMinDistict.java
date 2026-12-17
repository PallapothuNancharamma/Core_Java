package com.Arrays;

import java.util.Scanner;

public class KthMinDistict {
	//Finding the Kth Minimum unique elements

	public static void main(String[] args) {
		int[] arr= {1,4,4,6,7,2,8,3,2,9};
		int min=0;
		int index=-1;
		Scanner s=new Scanner(System.in);
		System.out.println("enter k");
		int k=s.nextInt();
		if(k<1||k>arr.length) {
			System.out.println("invalid k");
			return;
		}
		for(int i=0;i<k;i++) {
			index=-1;
			min=Integer.MAX_VALUE;
			for(int j=0;j<arr.length;j++) {
				if(arr[j]==min) {
					arr[j]=Integer.MAX_VALUE;
				}
				if(arr[j]<min) {
					min=arr[j];
					index=j;
				}
			}
			if(i!=k-1) {
				arr[index]=Integer.MAX_VALUE;
				
			}
			
		}
		System.out.println(min);

	}

}
