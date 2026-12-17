package com.checkedExceptions;
import java.io.File;
import java.io.IOException;
public class IOException1 {

	public static void main(String[] args) /* throws IOException */ {
		////it satisfies the complier by throwing the exception but we are not handling the exceptions here
		//File f=new File("C:\\ABHITHA\\html\\file12.txt");
		//f.createNewFile();
		
		
		
		//we are handling the exceptions here by using the try and catch blocks
		try {
		File f=new File("C:\\ABHITHA\\html\\file12.txt");
		f.createNewFile();
		}
		catch(IOException e){
			System.out.println(e.getMessage());
		}
		finally{
			System.out.println("finally");
		}

	}

}
