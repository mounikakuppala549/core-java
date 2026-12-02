package com.stringhandling;

import java.util.Scanner;

public class Isomorphic {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string1:");
		String s=sc.nextLine();
		
		System.out.println("Enter a String2:");
		String s1=sc.nextLine();
		

		boolean status = true;

		if (s.length() != s1.length()) {
			status = false;
		}

		for (int i = 0; i < s.length(); i++) {
			if (s.indexOf(s.charAt(i)) != s1.indexOf(s1.charAt(i))
					|| s.lastIndexOf(s.charAt(i)) != s1.lastIndexOf(s1.charAt(i))) {
				status = false;
				break;
			}
		}
		if (status) {
			System.out.println("Isomorphic");
		} else {
			System.out.println(" Not a Isomorphic");
		}
	}

}