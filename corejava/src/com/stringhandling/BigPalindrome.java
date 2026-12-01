package com.stringhandling;

import java.util.Scanner;

public class BigPalindrome {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        String longest = "";

        for (int i = 0; i < str.length(); i++) {

            for (int j = i + 1; j <= str.length(); j++) {

                String sub = str.substring(i, j);
                String rev = "";

                for (int k = sub.length() - 1; k >= 0; k--) {
                    rev = rev + sub.charAt(k);
                }

                if (sub.equals(rev) && sub.length() > longest.length()) {
                    longest = sub;
                }
            }
        }

        if (longest.isEmpty()) {
            System.out.println("No palindrome found");
        } else {
            System.out.println("Longest palindrome: " + longest);
        }

        sc.close();
    }
}

