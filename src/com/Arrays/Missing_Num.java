package com.Arrays;

import java.util.HashSet;
import java.util.Set;

public class Missing_Num {

	public static void main(String[] args) {
		int[] arr= {1,4,7,10,14,18,21};
		int n=arr[arr.length-1];
		Set<Integer> a=new HashSet<>();
		for(int i=0;i<arr.length;i++) {
			a.add(arr[i]);
		}
		for(int i=1;i<=n;i++) {
	
			if(a.add(i)) {
				System.out.print(i+" ");
				
			}
		}
		
		

	}

}
