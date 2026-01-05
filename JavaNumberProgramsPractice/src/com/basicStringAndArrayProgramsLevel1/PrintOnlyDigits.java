package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class PrintOnlyDigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.next();
		printOnlyDigits(s);

	}

	public static void printOnlyDigits(String s) {
		for (int i = 0; i <= s.length() - 1; i++) {
			char ch = s.charAt(i);
			if (Character.isDigit(ch)) {
				System.out.println(ch);
			}

		}
	}
}
