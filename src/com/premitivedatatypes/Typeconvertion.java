package com.premitivedatatypes;

public class Typeconvertion {
	double d=(double)105;
	int i=(int)109870009.9;
	int i1=(int)'a';
	char c=(char) 67;
	byte b1=(byte) 128;//1 byte 8 bits -128 to 127
	short s=(short) 34567;// 2 bytes 16 bits short range-32768 to 32767
	// literal 2147483649 of type int is out of range
	//int i2=(int) 2147483649;//4 bytes 32 bits integer range from -2147483648 to 21467483647
	int i2=(int) 2147483649L;
	boolean boo=true;
	public static void main(String[] args) {
		Typeconvertion obj=new Typeconvertion();
		System.out.println("double : "+obj.d);
		System.out.println("int : "+obj.i);
		System.out.println("char to int : "+obj.i1);
		System.out.println("int to char : "+obj.c);
		System.out.println("long to int : "+obj.i2);
		System.out.println("int to short : "+obj.s);
		
		
	}

}
