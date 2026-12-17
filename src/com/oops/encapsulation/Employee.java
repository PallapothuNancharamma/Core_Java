package com.oops.encapsulation;

public class Employee {
	private String  name;
	private int id;
	private int salary;
	private String password;
	Employee(String name,int id,int salary,String password){
		this.name=name;
		this.id=id;
		this.salary=salary;
		this.password=password;
	}
	public void set_Name(String name){
		this.name=name;
	}
	public void set_Id(int id) {
		this.id=id;
	}
	public void set_Salary(int salary) {
		this.salary=salary;
	}
	public void set_Password(String password) {
		this.password=password;
	}
	public String get_Name() {
		return name;
	}
	public int get_id() {
		return id;
	}
	public int get_Salary() {
		return salary;
	}
	public String get_Password() {
		return password;
	}
}
