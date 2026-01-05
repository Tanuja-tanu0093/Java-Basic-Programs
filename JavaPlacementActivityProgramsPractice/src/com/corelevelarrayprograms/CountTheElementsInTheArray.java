/*
2)WAPT to count the No. of elements in an array.??
-------------------------------------------------
Enter the size of an array
0
Enter the elemenst into an array
count: 0
Array is empty
-----------------------------------------------------
Enter the size of an array
5
Enter the elemenst into an array
10
20
30
40
50
count: 5

 */

package com.corelevelarrayprograms;

import java.util.Scanner;

public class CountTheElementsInTheArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size = sc.nextInt();
		int originalArray[] = new int[size];
		System.out.println("Enter the elemenst into an array");
		for (int i = 0; i <= originalArray.length - 1; i++) {
			originalArray[i] = sc.nextInt();

		}
		if (!countTheElementsInTheArray(originalArray)) {
			System.out.println("Array is empty");
		}

	}

	public static boolean countTheElementsInTheArray(int originalArray[]) {
		boolean elementsPresent = false;
		int count = 0;

		for (int i = 0; i <= originalArray.length - 1; i++) {
			elementsPresent = true;
			count++;

		}
		System.out.println("count: " + count);
		return elementsPresent;
	}

}
