/*7)
WAPT extract all the words present in the given String ???
--------------------------------------------------------
Test case :-1
-------------
Enter a string
Krishna id the father of all the world
Original String is:Krishna id the father of all the world
The words in the given string are:
Krishna
id
the
father
of
all
the
world

Test case 2:-
-----------
Enter a string

Original String is:
The words in the given string are:
String is empty:

-----------------------------------------------------------
 */
package com.corelevelstringprograms;

import java.util.Scanner;

public class ExtractAllTheWordsPresentInTheString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		System.out.println("Original String is:" + s);
		System.out.println("The words in the given string are:");
		if (s.length() > 0) {

			extractTheWordsPresentInTheString(s);
		} else {
			System.out.println("String is empty:");
		}

	}

	public static void extractTheWordsPresentInTheString(String s) {
		String splitArray[] = s.split(" ");
		for (int i = 0; i <= splitArray.length - 1; i++) {
			String sc = splitArray[i];
			System.out.println(sc);

		}
	}
}
