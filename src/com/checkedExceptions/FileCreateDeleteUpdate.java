package com.checkedExceptions;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileCreateDeleteUpdate {

	public static void main(String[] args) throws IOException,InterruptedException {
		File fc=new File("C:\\ABHITHA\\html\\file1.txt");
		fc.createNewFile();
		FileWriter fw=new FileWriter("C:\\ABHITHA\\html\\file1.txt");
		fw.write("hello , welcome to my file");
		fw.write("\n Hi , welcome to my file");
		fw.close();
		FileWriter fw1=new FileWriter("C:\\ABHITHA\\html\\file1.txt",false);//second arugment is for if it is true it is appending or
		//adding the file ,if it is false it is rewrite the file data
		fw1.write("\n updated code");
		fw1.close();
		FileWriter fw2=new FileWriter("C:\\ABHITHA\\html\\file1.txt",false);
		fw2.write("\n over riden content");
		fw2.close();//over ride the hole existing code code
		
		FileReader fr=new FileReader("C:\\ABHITHA\\html\\file1.txt");
		int i=fr.read();
		while(i!=-1) {
			System.out.print((char)i);
			i=fr.read();
			Thread.sleep(100);
		}
		fr.close();
		

	}

}
