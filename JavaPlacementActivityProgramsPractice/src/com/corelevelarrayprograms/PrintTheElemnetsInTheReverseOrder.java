/*
 3)WAPT Print the elements of an array in reverse order??
 ---------------------------------------------------------
 Enter the size of an array
0
Enter the elemenst into an array
The elements in the array in the reverse order are:
Array is empty
-------------------------------------------------------
Enter the size of an array
6
Enter the elemenst into an array
10
20
30
40
50
60
The elements in the array in the reverse order are:
60
50
40
30
20
10
 */
package com.corelevelarrayprograms;

import java.util.Scanner;

public class PrintTheElemnetsInTheReverseOrder {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size = sc.nextInt();
		int originalArray[] = new int[size];
		System.out.println("Enter the elemenst into an array");
		for (int i = 0; i <= originalArray.length - 1; i++) {
			originalArray[i] = sc.nextInt();

		}
		if (!printTheElementsInReverseOrder(originalArray)) {
			System.out.println("Array is empty");
		}
	}

	public static boolean printTheElementsInReverseOrder(int originalArray[]) {
		boolean elementsPresent = false;
		System.out.println("The elements in the array in the reverse order are:");
		for (int i = originalArray.length - 1; i >= 0; i--) {
			elementsPresent = true;
			int ele = originalArray[i];
			System.out.println(ele);
		}
		return elementsPresent;
	}

}
