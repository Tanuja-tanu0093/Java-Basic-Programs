/* 1)
 * WAPT Print all elements in an array???
 --------------------------------------------
 Enter the size of the string 
0
Enter the elements into an array
The elements present in the given array are:
Array is empty
---------------------------------------------
Enter the size of the array 
1
Enter the elements into an array
10
The elements present in the given array are:
10

 */

package com.corelevelarrayprograms;

import java.util.Scanner;

public class PrintAllTheElementsInTheArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array ");
		int size = sc.nextInt();
		int originalArray[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= originalArray.length - 1; i++) {
			originalArray[i] = sc.nextInt();
		}

		if (!printTheElementsInTheArray(originalArray)) {
			System.out.println("Array is empty");
		}
	}

	public static boolean printTheElementsInTheArray(int originalArray[]) {
		boolean elementsPresent = false;
		System.out.println("The elements present in the given array are:");
		for (int i = 0; i <= originalArray.length - 1; i++) {
			int ele = originalArray[i];
			elementsPresent = true;
			System.out.println(ele);
		}
		return elementsPresent;
	}
}
