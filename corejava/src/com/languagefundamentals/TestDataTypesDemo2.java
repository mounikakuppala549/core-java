package com.languagefundamentals;

import java.math.BigInteger;
import java.math.BigDecimal;
public class TestDataTypesDemo2 {
	
	Integer i=10;//auto boxing
	Character c='A';
	
	String s="Vcube";
	StringBuffer sb1=new StringBuffer("java");//cannot from string to stringbuffer
	StringBuilder sb2=new StringBuilder("mounika");
	
	BigInteger bi1 = new BigInteger("3456789122345");
	BigDecimal bd1=new BigDecimal("27374388985843756");
	private BigInteger bi2;	

	public static void main(String[] args) {
		System.out.println("main method started");
		TestDataTypesDemo2 t1=new TestDataTypesDemo2();
		
		t1.i=100;
		int a=t1.i;//auto unboxing
		System.out.println(t1.i);
		System.out.println(t1.c);
		
		System.out.println(t1.s);
		System.out.println(t1.sb1);
		System.out.println(t1.sb2);
		
		System.out.println(t1.bi1);
		System.out.println(t1.bd1);
		
		
		
		System.out.println("main method ended");
		

	}

}
