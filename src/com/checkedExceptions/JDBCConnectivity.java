package com.checkedExceptions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCConnectivity {

	//statisfying the compile so we are declaring that class not found exception
	public static void main(String[] args) throws ClassNotFoundException,SQLException {
	
	
		Class.forName("com.mysql.cj.jdbc.Driver");//successfully loded the driver class
		System.out.println("driver class loaded");
		//A connection (session) with a specific database. SQL statements are executed and results are returned within the context of a connection.

       //A Connection object's database is able to provide information describing its tables, its supported SQL grammar, its stored procedures,
      //the capabilities of this connection, and so on. This information is obtained with the getMetaData method.
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch79","root","03-June-2004");//connection establish
		System.out.println("the connection object is created");
		
		//creating the statement object
		Statement st=con.createStatement();
		
		
		//creating the result set,and display the table info
		String sql="select*from employee";
		ResultSet rt=st.executeQuery(sql);
		while(rt.next()) {
			String name=rt.getString("empname");
			int id=rt.getInt("empno");
			int salary=rt.getInt("sal");
			System.out.println(name);
			System.out.println(id);
			System.out.println(salary);
			System.out.println("**********************************");
			
			
		}
		
		
	
		

	}

}
