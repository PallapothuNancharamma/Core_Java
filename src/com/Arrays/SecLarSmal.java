package com.Arrays;

public class SecLarSmal {

	public static void main(String[] args) {
		int[] arr= {3,2,1,6,7,8,9,55,6,22,33,87,92,17,98,0};
		int max=arr[0];
		int s_max=arr[0];
		int min=arr[0];
		int s_min=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				s_max=max;
				max=arr[i];
			}
			else if(arr[i]<max &&arr[i]>s_max) {
				s_max=arr[i];
			}
			if(min>arr[i]) {
				s_min=min;
				min=arr[i];
			}
			else if(min<arr[i] && s_min>arr[i]) {
				s_min=arr[i];
			}
		}
		System.out.println("second large "+s_max);
		System.out.println("second min "+s_min);

	}

}
