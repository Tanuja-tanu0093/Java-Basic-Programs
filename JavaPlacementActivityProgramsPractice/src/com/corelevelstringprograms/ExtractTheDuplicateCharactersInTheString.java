/*
6) WAPT extract all the duplicate characters from a given string.??
------------------------------------------------------------------
Enter a string
Krishnakr
Original String :-Krishnakr
r

------------------------------------------------
Enter a string
krishna
Original String :-krishna
No duplicate characters 
 */

package com.corelevelstringprograms;

import java.util.Scanner;

public class ExtractTheDuplicateCharactersInTheString {

	static char visited = Character.MIN_VALUE;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.next();
		System.out.println("Original String :-" + s);
		char charArray[] = toCharArray(s);

		if (!printTheDuplicateCharactersInTheString(charArray)) {
			System.out.println("No duplicate characters ");
		}

	}

	public static char[] toCharArray(String s) {
		char charArray[] = new char[s.length()];
		for (int i = 0; i <= s.length() - 1; i++) {
			char ch = s.charAt(i);
			charArray[i] = ch;
		}
		return charArray;
	}

	public static boolean printTheDuplicateCharactersInTheString(char charArray[]) {
		boolean duplicatePresent = false;
		for (int i = 0; i <= charArray.length - 1; i++) {
			char ele1 = charArray[i];
			if (ele1 != visited) {
				for (int j = i + 1; j <= charArray.length - 1; j++) {
					char ele2 = charArray[j];
					if (ele1 == ele2 && ele2 != visited) {
						duplicatePresent = true;
						charArray[j] = visited;
						System.out.println(ele1);
						break;
					}
				}

			}
		}
		return duplicatePresent;

	}
}
