package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class ToExtractAllTheCharactersFromTheString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.next();
		extractTheCharactersFromTheString(s);

	}

	public static void extractTheCharactersFromTheString(String s) {
		System.out.println("The characters in the string=" + s + " are:");

		for (int i = 0; i <= s.length() - 1; i++) {
			System.out.println(s.charAt(i));
		}
	}

}
