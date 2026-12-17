package com.Arrays;

import java.util.Scanner;

public class KthMinValue {

	public static void main(String[] args) {
		int index=0;
		int[] arr= {2,4,1,6,8,9,10};
		Scanner s=new Scanner(System.in);
		System.out.println("enter k");
		int k=s.nextInt();
		int min=0;
		for(int i=0;i<k;i++) {
			 min=Integer.MAX_VALUE;
			index=-1;
			for(int j=0;j<arr.length;j++) {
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
