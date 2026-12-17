package com.Arrays;

import java.util.Arrays;

public class GreatestElementReplaceWithCurrentElement {

	public static void main(String[] args) {
		int[] arr= {1,9,6,7,12,17,3};
		int[] result=new int[arr.length];
		int max=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
				
			}
		}
		
		
		for(int i=0;i<arr.length;i++) {
			int k=i;
			for(int j=0;j<arr.length;j++) {
				
				if(k>=arr.length) {
					k=0;
				}
				if(arr[i]<arr[k]) {
					result[i]=arr[k];
					break;
				}
				else if(arr[i]==max) {
					result[i]=-1;
				}
				k++;
				
				
		}
		

	}
		System.out.println(Arrays.toString(result));


}
}
