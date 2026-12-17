package com.Arrays;

public class MaxSubArray {

	public static void main(String[] args) {
		int[] nums= {-2,1,-3,4,-1,2,1,-5,4};
		int max=0;
		int f=0;
		int s=0;
		for(int i=0;i<nums.length;i++) {
			int sum=0;
			for(int j=i;j<nums.length;j++) {
				sum+=nums[j];
				if(sum>max) {
					max=sum;
					f=i;
					s=j;
				}
			}
		
		}
		System.out.println(max);
		System.out.println(f +" "+s);
	}

}
