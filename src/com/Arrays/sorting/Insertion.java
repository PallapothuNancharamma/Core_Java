package com.Arrays.sorting;

import java.util.Arrays;

public class Insertion {

	public static void main(String[] args) {
		int[] arr= {2,4,1,6,9,3,7};
		int temp=0;
		for(int i=1;i<arr.length;i++) {
			int j=i;
			temp=arr[i];
			while(j>0&&arr[j-1]>temp) {
				arr[j]=arr[j-1];
				j=j-1;
			}
			arr[j]=temp;
			
		}
		System.out.println(Arrays.toString(arr));

	}

}
