package com.premitivedatatypes;

public class BoxingUnBoxing {
	int id1=100;
	int marks1=99;
	boolean pass_status1=true;
	
	
	
	//Auto-Boxing
	Integer id=id1;
	Integer marks=marks1;
	Boolean pass_status=pass_status1;
	
	
	
	//Auto Un-Boxing
	int id2=id1;
	int marks2=marks1;
	boolean pass_status2=pass_status1;
	

	public static void main(String[] args) {
		
		 BoxingUnBoxing o=new  BoxingUnBoxing();
		 //Boxing values
		 System.out.println("id: "+o.id1);
		 System.out.println("marks: "+o.marks1);
		 System.out.println("pass status: "+o.pass_status1);
	
		 //Un Boxing
		 System.out.println("id: "+o.id2);
		 System.out.println("marks: "+o.marks2);
		 System.out.println("pass status: "+o.pass_status2);

	}

}
