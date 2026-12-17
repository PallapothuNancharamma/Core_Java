package com.Arrays;

import java.util.Arrays;

public class movZerosEnd {

	public static void main(String[] args) {
		int[] a= {0,2,0,8,7,0,5,0,0,5,1,2};
		int j=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]!=0) {
				a[j]=a[i];
				j++;
			}
		}
		while(j<a.length) {
			a[j]=0;
			j++;
		}
		System.out.println(Arrays.toString(a));
	}

}
