package com.Arrays;

import java.util.Arrays;

public class Sum_Pre_Next {

	public static void main(String[] args) {
		int[] a= {10,20,30,40,50,60};
		int[] result=new int[a.length];
		
		int sum=0;
		for(int i=0;i<a.length;i++) {
			int next=i+1;
			int pre=i-1;
			if(i==0) {
				sum=a[i]+a[next];
				result[i]=sum;
			}
			else if(i==a.length-1) {
				sum=a[pre]+a[i];
				result[i]=sum;
				
			}
			else {
				sum=a[pre]+a[next];
				result[i]=sum;
			}
			
		}
		System.out.println(Arrays.toString(result));
		

	}

}
