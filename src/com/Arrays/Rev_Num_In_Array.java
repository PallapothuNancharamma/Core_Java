package com.Arrays;

import java.util.Arrays;

public class Rev_Num_In_Array {

	public static void main(String[] args) {
		
		int[] a= {11,23,45,67,62,123};
		int[] result=new int[a.length];
		int rem=0;
		for(int i=0;i<a.length;i++) {
			int n=a[i];
			int res=0;
			while(n>0) {
					rem=n%10;
					res=res*10+rem;
					n=n/10;
					
				}
			result[i]=res;
			}
			
			
		System.out.println("the reverse digit array is: "+Arrays.toString(result));
		}

	

}
