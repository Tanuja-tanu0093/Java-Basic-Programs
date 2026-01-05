package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class PrintAlphabetsDigitsSpecialCharacters {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = sc.next();
		printAlphabetsDigitsSpecialCharacters(s);
	}

	public static void printAlphabetsDigitsSpecialCharacters(String s) {
		for (int i = 0; i <= s.length() - 1; i++) {
			char ch = s.charAt(i);
			if (Character.isAlphabetic(ch)) {
				System.out.print(ch+" ");
			} else if (Character.isDigit(ch)) {
				System.out.print(ch+" ");
			} else {
				System.out.print(ch+" ");
			}
		}
	}

}
