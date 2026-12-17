package com.oops.abstraction;
interface Interface{
	public static   void add() {//interface allows static methods,and also public-static methods
		System.out.println("interface");//protected methods are not allowed
		//only public methods are not allowed
	}
	public void sub();//abstract methods , with public scope will alow for the method declaration
	
	
	private int mul(int a,int b) {//will not over ride
		return a*b;
	}
	
	
	public default double div(int a,int b) {// default methods which are common to all the classes,then we decalre it as default.
		return a/b;
	}
}
class Abstract1 implements Interface{
	/*@Override
	public  void add() {
		System.out.println("child");//interface implemented any method ,we can't over ride that method inside implemented class
	}*/
	@Override
	public void sub() {//we can implement the 
		System.out.println("child sub");
	}
	 double  mod(int a,int b) {
		 int c=a/b;
		 return c;
	 }
	@Override
	public double div(int a,int b) {
		return a/b;
	}
	/*
	 * @Override
	 *  public int mul(int a ,int b) {//we cant over ride the private methods
	 *  return a*b;
	 *   }
	 */
	
}
class A extends Abstract1{
	
}


public class TestInterfacesAbstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
