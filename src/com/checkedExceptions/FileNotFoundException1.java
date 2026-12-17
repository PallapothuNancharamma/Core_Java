package com.checkedExceptions;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileNotFoundException1 {
	//by throws the exception to satisfy the compiler but we are not handle the exception by throwing the exception
	/*
	 * public static void main(String[] args) throws
	 * FileNotFoundException,IOException{ FileReader fr=new
	 * FileReader("C:\\ABHITHA\\htm\\file12.txt"); 
	 * int i=fr.read(); while(i!=-1) {
	 * System.out.println(i);
	 *  i=fr.read(); }
	 */
	//we can handle the exception by try ,catch blocks
	public static void main(String[] args)throws IOException ,FileNotFoundException, InterruptedException 
	{
		FileWriter fw=new FileWriter("C:\\ABHITHA\\html\\file123.txt");
		fw.write("hi this is my text");
		fw.close();


		FileReader fr=new FileReader("C:\\ABHITHA\\html\\file123.txt");
		int i=fr.read();
		while(i!=-1) {
			System.out.print((char)i);
			i=fr.read();
			Thread.sleep(100);
			
		}
		fr.close();

	}


}

