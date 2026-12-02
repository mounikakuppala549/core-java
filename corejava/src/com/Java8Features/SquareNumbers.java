package com.Java8Features;


interface input{
	void square(int n);
}

public class SquareNumbers {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		input i=(n)->{
			 int result=n*n;
			
			 
			 System.out.println("result is:"+result);
		};
		
		i.square(50);
		
		System.out.println("main method ended");

	}

}
