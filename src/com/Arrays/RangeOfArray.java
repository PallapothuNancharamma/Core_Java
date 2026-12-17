package com.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class RangeOfArray {

	public static void main(String[] args) {
		int[][] arr= {{1,3},{2,5},{1,9},{5,6}};
		int check=0;
		for(int i=0;i<arr.length;i++){
			int start=arr[i][0];
			int end=arr[i][1];
			check=0;
			for(int j=0;j<arr.length-1;j++) {	
				int nextStart=arr[i][0];
				int nextEnd=arr[i][1];
				if(i!=j && start>=nextStart && end>=nextEnd) {
					check=1;
					
					break;
				}
				else if(i==arr.length-1) {
					int nextStart1=arr[0][0];
					int nextEnd1=arr[0][1];
					if(start>=nextStart1 && end>=nextEnd1) {
						check=1;
						break;
					}
					
					
				}
				
			}
			System.out.println(check);
		}
		
	}

}
