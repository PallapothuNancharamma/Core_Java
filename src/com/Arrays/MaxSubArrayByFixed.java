package com.Arrays;

public class MaxSubArrayByFixed {

	public static void main(String[] args) {
		int[] arr= {5,-1,5,7,9,8};
		int max=0;
		int temp=0;
		int k=0;

		for(int i=0;i<arr.length;i++) {
			int sum=0;
			int x=i;//start from the first 
			for(int j=0;j<3;j++) {
				sum+=arr[x];
				x++;
				if(x==arr.length) {
					x=0;
				}
				
				
			}
			if(sum>max) {
				max=sum;
			}
				
		}
		System.out.println(max);


	}

}
