package com.corelevelstringprograms;

import java.util.Scanner;

/* 2) WAPT to print Only Alphabets
Enter a string
UmaMahesh@143
Original string is:UmaMahesh@143
The alphabets present in the string s= UmaMahesh@143 are:
[U m a M a h e s h ]
----------------------------------------------------------
Enter a string
1234567
Original string is:1234567
The alphabets present in the string s= 1234567 are:
No Alphabets are present

 */
public class PrintOnlyAlphabets {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();

		System.out.println("Original string is:" + s);
//		if (s.length() > 0) {
//			System.out.println("String is empty");
//		}
		if (!printOnlyAlphabets(s)) {
			System.out.println("No Alphabets are present");
		}
	}

	public static boolean checkAlphabet(char ch) {
		return ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z'));
	}

	public static boolean printOnlyAlphabets(String s) {
		boolean alphabetPresent = false;
		System.out.println("The alphabets present in the string s= " + s + " are:");
		for (int i = 0; i <= s.length() - 1; i++) {
			char ch = s.charAt(i);
			if (checkAlphabet(ch)) {
				alphabetPresent = true;
				System.out.print(ch + " ");
			}
		}
		return alphabetPresent;

	}

}
