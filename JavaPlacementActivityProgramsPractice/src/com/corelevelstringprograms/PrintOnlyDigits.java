/* 3) WAP to print only digits in the given string
Enter a String
Krishna@45743724785786
Original String is:Krishna@45743724785786
The digits in the given string is=Krishna@45743724785786 are:
[4 5 7 4 3 7 2 4 7 8 5 7 8 6 ]
-----------------------------------------------------
Enter a String

Original String is:
The digits in the given string is= are:
No digits present

 */

package com.corelevelstringprograms;

import java.util.Scanner;

public class PrintOnlyDigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.nextLine();
		System.out.println("Original String is:" + s);
		if (!printOnlyDigits(s)) {
			System.out.println("No digits present");
		}

	}

	public static boolean checkDigit(char ch) {
		return (ch >= '0' && ch <= '9');
	}

	public static boolean printOnlyDigits(String s) {
		boolean digitsPresent = false;
		System.out.println("The digits in the given string is=" + s + " are:");
		for (int i = 0; i <= s.length() - 1; i++) {
			char ch = s.charAt(i);
			if (checkDigit(ch)) {
				digitsPresent = true;
				System.out.print(ch + " ");
			}

		}
		return digitsPresent;
	}

}
