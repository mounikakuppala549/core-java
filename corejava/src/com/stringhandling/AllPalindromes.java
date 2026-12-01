
package com.stringhandling;

import java.util.Scanner;

public class AllPalindromes {

    public static void main(String[] args) {

        System.out.println("main method started");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String :");

        String str = sc.nextLine();

        String rev = "";

        for (int i = 0; i < str.length(); i++) {

            for (int j = i + 1; j <= str.length(); j++) {

                String sub = str.substring(i, j);

                rev = "";

                for (int k = sub.length() - 1; k >= 0; k--) {

                    rev = rev + sub.charAt(k);
                }

                if (sub.equals(rev) && sub.length() > 1) {

                    System.out.println(sub);
                }
            }
        }

        System.out.println("main method ended");

        sc.close();
    }
}
