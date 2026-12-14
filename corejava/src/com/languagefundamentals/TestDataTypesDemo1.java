package com.languagefundamentals;


//primitive data types
public class TestDataTypesDemo1 {
	
	
	// instance variables 
	
	byte b=127;
	byte b1=-128;
	
	//by default RHS numbers are int type.
	
	byte b2=(byte)130;//type mismatch:cannot convert from int to byte
	
	//-32768 to 32767
	short s=32767 ;//2 bytes=16 bits:2^15
	short s1=(short)32768;//type mismatch :cannot convert from int to short
	
	
	int i =2147483647;//4 bytes=32bits:-2^31 to 2^31
//	int i1=2147483648;//the literal 2147483648 of type int is out of range
	
	int i1=(int)2147483648L;// type mismatch:cannot convert from long to int
	
	long l=9223372036854775807L;//8 bytes=64 bits:-2^63 to (2^63)-1
	
	float f=55;
	float f1=55.5f;
	double d=56.145674874590463563773466;
	char c='A';
	char c1=65;//ascii code
	
	char c2='\u0040';//hex char
	boolean boo =true;

	public static void main(String[] args) {
		TestDataTypesDemo1 t1=new TestDataTypesDemo1();
		System.out.println("byte value:"+ t1.b);
		System.out.println("byte value:"+t1.b1);
		System.out.println("byte value:"+t1.b2);
		System.out.println("short value:"+t1.s);
		System.out.println("short value:"+t1.s1);
		System.out.println("int value:"+t1.i);
		System.out.println("int value:"+t1.i1);
		System.out.println("long value:"+t1.l);
		System.out.println("float value:"+t1.f);
		System.out.println("float value:"+t1.f1);
		System.out.println("double value:"+t1.d);
		System.out.println("char value:"+t1.c);
		System.out.println("char value:"+t1.c1);
		System.out.println("char value:"+t1.c2);

		System.out.println("boolean value:"+t1.boo);
		
		if(t1.boo) {
		System.out.println("good morning");	
		}

	}

}
