package com.checkedExceptions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCExample {

	public static void main(String[] args)throws ClassNotFoundException, SQLException{
		Class.forName("com.mysql.cj.jdbc.Driver");//declare the class not found exception here
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch79","root","03-June-2004");
		Statement st=con.createStatement();
		try {
		 String sql = "delete from employee where empno=3";//deleting employee
		
		
		int i=st.executeUpdate(sql);
		}//executeUpdate is a method in statement interface ,so it returns integer values i.e,no of rows effected
		catch(SQLException e) {
			System.out.println("does not exists");
			System.err.println(e.getMessage());
		}
		
		
		String sql1="select *from employee";
		ResultSet rs=st.executeQuery(sql1);
		
		
		
		while(rs.next()) {
			int no=rs.getInt("empno");
			String name =rs.getString("empname");
			int sal=rs.getInt("sal");
			System.out.println(no);
			System.out.println(name);
			System.out.println(sal);
			System.out.println("**************************");
			

		}
		rs.close();
		st.close();
		con.close();

	}

}
