/*
4) WAP to print only the special characters present in the string
Enter a String
Krishna@!@#$%^&*234567890
The original string is:Krishna@!@#$%^&*234567890
The special characters present in the string :Krishna@!@#$%^&*234567890are:
[@ ! @ # $ % ^ & * ]
--------------------------------------------------------
Enter a String

The original string is:
The special characters present in the string :are:
No special characters present
---------------------------------------------------------------
Enter a String
jdsjfjstjdryufj
The original string is:jdsjfjstjdryufj
The special characters present in the string :jdsjfjstjdryufjare:
No special characters present

*/
package com.corelevelstringprograms;

import java.util.Scanner;

public class PrintOnlySpecialCharacters {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		System.out.println("The original string is:" + s);
		if (!printOnlySpecialSymbols(s)) {
			System.out.println("No special characters present");
		}
	}

	// If a character is not a digit(0 to 9) and not a alphabet either in
	// (uppercase(A to Z) or lowercase(a to z) ) then character must be a special
	// characters
	public static boolean checkSpecialCharacter(char ch) {
		return !((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9'));
	}

	public static boolean printOnlySpecialSymbols(String s) {
		boolean specialCharacterPresent = false;
		System.out.println("The special characters present in the string :" + s + "are:");
		for (int i = 0; i <= s.length() - 1; i++) {
			char ch = s.charAt(i);
			if (checkSpecialCharacter(ch)) {
				specialCharacterPresent = true;
				System.out.print(ch + " ");
			}
		}
		return specialCharacterPresent;
	}
}
