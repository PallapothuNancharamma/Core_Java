package com.premitivedatatypes;

import java.math.BigDecimal;
import java.math.BigInteger;

public class BigIntegerDecimal {

	public static void main(String[] args) {
		
		BigInteger bi=new BigInteger("345778567678642");
		BigDecimal di=new BigDecimal("234344565667878");
		
		System.out.println(bi);
		System.out.println(di);
		System.out.println(bi.add(bi));
		
		
	}

}
