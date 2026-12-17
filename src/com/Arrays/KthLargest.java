package com.Arrays;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class KthLargest {

	public static void main(String[] args) {
		int index=0;
		int[] arr= {4,5,2,7,9,10};
		Scanner s=new Scanner(System.in);
		System.out.println("enter k:");
		int k=s.nextInt();
		
		int count=0;
		for(int i=0;i<k;i++){
			int max=0;
			index=-1;
			for(int j=0;j<arr.length;j++) {
				if(arr[j]>max) {
					max=arr[j];
					index=j;
				}
				
			}
			if(i!=k-1) {
			arr[index]=Integer.MIN_VALUE;
			}
			
		}
		System.out.println(arr[index]);
		

	}

}
