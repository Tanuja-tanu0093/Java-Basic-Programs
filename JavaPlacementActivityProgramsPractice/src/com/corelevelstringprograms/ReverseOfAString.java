/*5)  WAPT Reverse a given String 

---------------------------------------

Enter a string
Krishna
Original String :-Krishna
Reverse String :-anhsirK
--------------------------------------------
Enter a string

Original String :-
Reverse Of A String is
String is empty

*/

package com.corelevelstringprograms;

import java.util.Scanner;

public class ReverseOfAString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.nextLine();
		System.out.println("Original String :-" + s);
		if (!reverseOfString(s)) {
			System.out.println("String is empty");
		}

	}

	public static boolean reverseOfString(String s) {
		boolean isStringEmpty = false;
		String reverse = "";
		for (int i = 0; i <= s.length() - 1; i++)

		{
			isStringEmpty = true;
			char ch = s.charAt(i);
			reverse = ch + reverse;
		}
		System.out.println("Reverse Of A String is" + reverse);
		return isStringEmpty;
	}

}
