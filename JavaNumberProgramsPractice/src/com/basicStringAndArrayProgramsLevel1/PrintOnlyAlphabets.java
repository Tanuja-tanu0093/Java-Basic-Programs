package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class PrintOnlyAlphabets {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.next();
		printOnlyAlphabets(s);

	}

	public static void printOnlyAlphabets(String s) {
		System.out.println("The alphabets in the given string=" + s + "are:");
		for (int i = 0; i <= s.length() - 1; i++) {
			char ch = s.charAt(i);
			if (Character.isAlphabetic(ch)) {
				System.out.println(ch);
			}
		}
	}
}
