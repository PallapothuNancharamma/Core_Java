package com.Arrays;

import java.util.HashSet;
import java.util.Set;

public class Frequent_Count {

	public static void main(String[] args) {
		int[] arr= {1,2,1,3,1,2,4,3,5,6,1,4,2};
		Set<Integer> s=new HashSet<>();
		for(int i=0;i<arr.length;i++) {
			
			int count=0;
			
			if(!s.contains(arr[i])) {
				s.add(arr[i]);

				for(int j=0;j<arr.length;j++) {

					if(arr[i]==arr[j]) {
						
						count++;
					}

				}
				System.out.println(arr[i]+" ->"+count);

			}
		}

	}

}
