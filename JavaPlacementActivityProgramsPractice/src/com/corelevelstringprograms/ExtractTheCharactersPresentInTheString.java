package com.corelevelstringprograms;

import java.util.Scanner;

/*1) WAPT extract all the characters present in the given String
Enter the String
UmaMahesh
The original String is:UmaMahesh
The characters present in the string s= UmaMahesh are:
[U m a M a h e s h ]
----------------------------------------------------
Enter the String

The original String is:
The characters present in the string s=  are:
String is empty.....
*/
public class ExtractTheCharactersPresentInTheString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String s = sc.nextLine();
		System.out.println("The original String is:" + s);
		if (!extractTheCharactersPresentInTheString(s)) {
			System.out.println("String is empty.....");
		}

	}

	public static boolean extractTheCharactersPresentInTheString(String s) {
		boolean charactersPresent = false;
		System.out.println("The characters present in the string s= " + s + " are:");
		for (int i = 0; i <= s.length() - 1; i++) {
			charactersPresent = true;
			char ch = s.charAt(i);

			System.out.print(ch + " ");
		}
		return charactersPresent;

	}

}
