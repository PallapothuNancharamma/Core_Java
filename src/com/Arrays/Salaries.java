package com.Arrays;

import java.util.Arrays;

public class Salaries {

	public static void main(String[] args) {
		int[] salary= {25000,40000,30000,50000,35000};
		int max=salary[0];
		int s_max=salary[0];
		int min=salary[0];
		int count=0;
		long bill=0;
		for(int i=0;i<salary.length;i++) {
			if(salary[i]>max) {
				s_max=max;
				max=salary[i];
				}
			else if(salary[i]<max && s_max<salary[i]) {
				s_max=salary[i];
			}
			if(min>salary[i]) {
				min=salary[i];
			}
			bill+=salary[i];
			if(salary[i]>30000) {
				count++;
			}
		}

		System.out.println("max:"+max);
		System.out.println("second max "+s_max);
		System.out.println("min "+min);
		System.out.println("count of salary more than 30000 "+count);
		System.out.println("final bill "+bill);
		System.out.println(Arrays.toString(salary));
	}

}
