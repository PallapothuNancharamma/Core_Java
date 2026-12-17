package com.Arrays;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {
		int[] arr= {4,3,2,1};
		System.out.println("before sorting "+Arrays.toString(arr));
		divide(arr);
		System.out.println(Arrays.toString(arr));
	

	}
	public static void divide(int[] arr) {
		if(arr.length==1) {
			return ;
		}
		int i=0;
			int[] left=new int[arr.length/2];
			int[] right=new int[arr.length-left.length];
		    for(i=0;i<left.length;i++) {
		    	left[i]=arr[i];
		    }
			for(int j=0;j<right.length;j++) {
				right[j]=arr[i++];
				
			}
			divide(left);
			System.out.println("left "+Arrays.toString(left));
			divide(right);
			System.out.println("right "+Arrays.toString(right));
			merge(arr,left,right);
			
		}
	public static void merge(int arr[], int[] l, int[] r) {

	    int i = 0;
	    int j = 0;
	    int k = 0;

	    while(i < l.length && j < r.length) {

	        if(l[i] < r[j]) {
	            arr[k++] = l[i++];
	        }
	        else {
	            arr[k++] = r[j++];
	        }
	    }

	    // Copy remaining left elements
	    while(i < l.length) {
	        arr[k++] = l[i++];
	    }

	    // Copy remaining right elements
	    while(j < r.length) {
	        arr[k++] = r[j++];
	    }

	
	}
		
		
		
	}


