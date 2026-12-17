package com.oops.inheritance;

class Account{
	private String name;
	private  int no;
	private double account_Balance;
	private double loan_Amount;
	int a=10;
	
	public double getLoan_Amount() {
		return loan_Amount;
	}
	public void setLoan_Amount(double loan_Amount) {
		this.loan_Amount = loan_Amount;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getNo() {
		return no;
	}
	public void setNo(int no) {
		this.no = no;
	}
	public double getAccount_Balance() {
		return account_Balance;
	}
	public void setAccount_Balance(double account_Balance) {
		this.account_Balance = account_Balance;
	}
	public double deposite(double deposite) {
		account_Balance+=deposite;
		return account_Balance;
		
	}
	public double withDraw(double withdraw) {
		account_Balance-=withdraw;
		return account_Balance;
	}
	public double interest() {
		return 0;
		
	}
	void show() {
		System.out.println("parent");
	}
	
	
}
class SBI extends Account{
	int a=20;
	@Override
	public double interest( ){
		
		return 0.3*super.getLoan_Amount();
		
	}
	
	  void show() {
		  System.out.println("child"); 
		  }
	
}

class Icici extends Account{
	@Override
	public double interest( ){
		double amt=super.getLoan_Amount();
		return 0.2*amt;
		
	}
	
}
public class Test2 {

	public static void main(String[] args) {
		SBI c=new SBI(); 
		Account p=new Account();
		Account pc=new SBI();
		SBI c1=(SBI)pc;
		/*
		 * SBI s=new SBI(); System.out.println("welcome back to SBI bank!!!!....");
		 * s.setName("abhi"); s.setNo(1); s.setLoan_Amount(100000);
		 * System.out.println("Name: "+s.getName());
		 * System.out.println("account no: "+s.getNo());
		 * System.out.println("loan amount: "+s.getLoan_Amount());
		 * System.out.println("interest: "+s.interest());
		 * System.out.println("deposite: "+s.deposite(10000));
		 */
		System.out.println(p.a);//parent cls object will execute the parent cls data first =10
		System.out.println(c.a);//child cls object will execute the child cls data first =20
		System.out.println(pc.a);//upcasting ->10 parent variable data
		System.out.println(c1.a);//downcasting->20 child cls variable data
		pc.show();//child object parent reference is upcasting here,we can access the child cls method if the method in both parent and child cls.->child
		          //if does not having the method in child then it will execute the parent cls method
		c1.show();//downcasting excutes the child class methods
		

	}

}
