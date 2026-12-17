package com.Arrays;

public class Mis_Num_Dup {

	public static void main(String[] args) {
		int[] a= {1,3,5,7,9,11};
		for(int i=0;i<a.length-1;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]-a[j]!=1) {
					int n=a[j]-a[i];
					for(int k=0;k<n-1;i++) {
						int l=a[i]+1;
						System.out.print(" "+l);
						k++;
					}
				}
		}
		}
	}

}
