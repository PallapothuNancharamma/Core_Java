package com.javaintroduction;

public class Arrays1 {

	public static void main(String[] args) {
		int a[]= {1,-3,-4,3,-18,0,-23,45,90,-27};
		int pos=0;
		int neg=0;
		int zero=0;
		for(int e:a)
		{
			if(e<0) {
				neg++;
			}
			else if(e>0) {
				pos++;
			}
			else {
				zero++;
			}
		}
		System.out.println("positive count in arrays :"+pos);
		System.out.println("negative count in arrays :"+neg);
		System.out.println("zeros count in arrays :"+zero);

	}

}
