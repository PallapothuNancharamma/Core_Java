package com.javaintroduction;

public class BinarySearch {

	public static void main(String[] args) {
		int arr[]= {13,24,35,47,58,63,86,90};
		int first=0;
		int last=arr.length-1;
		int mid;
		int index=-1;
		int target=58;
		while(first<=last) {
			mid=(first+last)/2;
			if(arr[mid]==target) {
				index=mid;
				break;
				
			}
			else if(target>arr[mid]) {
				first=mid+1;
			}
			else if(target<arr[mid]) {
				last=mid-1;
			}
		}
		if(index!=-1) {
			System.out.println(target+" element found at index "+index);
		}
		else {
			System.out.println("target element not found");
		}

	}

}
