package com.javaConstructors;

public class No_Arg {
	int emp_id;
	String emp_name;
	int salary;
	No_Arg(){
		emp_id=1;
		emp_name="abhi";
		salary=400000;
	}

	public static void main(String[] args) {
		No_Arg s=new No_Arg();
		s.details();
		

	}
	void details() {
		System.out.println("emp id: "+emp_id);
		System.out.println("emp name : "+emp_name);
		System.out.println("emp salary: "+salary);
	}

}
