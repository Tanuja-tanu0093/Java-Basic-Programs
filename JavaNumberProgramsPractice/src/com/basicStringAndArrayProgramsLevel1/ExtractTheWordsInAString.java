package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class ExtractTheWordsInAString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		extractTheWordsInString();

	}

	public static void extractTheWordsInString() {

		String s = "My Love Name Is Uma Mahesh";
		String[] str = s.split(" ");
		for (int i = 0; i <= str.length - 1; i++) {
			System.out.println(str[i]);
		}

	}

}
