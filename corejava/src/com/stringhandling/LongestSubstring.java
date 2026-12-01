package com.stringhandling;

import java.util.Scanner;

public class LongestSubstring {

	public static void main(String[] args) {
	System.out.println("main method started");
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter a String:");
	String str=sc.nextLine();
	String longest="";
	
	for(int i=0;i<str.length();i++) {
		for(int j=i+1;j<=str.length();j++) {
		
			String sub=str.substring(i,j);
			boolean unique =true;
			
			for(int k=0;k<sub.length();k++) {
				char ch=sub.charAt(k);
				
				if(sub.indexOf(ch)!=sub.lastIndexOf(ch)){
					unique=false;
					break;
					
				}
			
			}
			if(unique&&sub.length()>longest.length()) {
				longest=sub;
			}
		}
	}
	System.out.println("longest substring:"+longest);
	System.out.println("length:"+longest.length());

	System.out.println("main method ended");

	}

}
