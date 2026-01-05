package com.level3_arrayPrograms;

import java.util.Scanner;

public class SecondLargestElementInAnArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements of an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("The second largest element =" + secondLargestElement(arr));
	}

	public static int secondLargestElement(int arr[]) {

		int largest = 0;
		int secondLargest = 0;
		if (arr[0] > arr[1]) {
			largest = arr[0];
			secondLargest = arr[1];
		} else {
			largest = arr[1];
			secondLargest = arr[0];

		}

		for (int i = 2; i <= arr.length - 1; i++) {
			if (arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];
			} else if (arr[i] > secondLargest && arr[i] != largest) {
				secondLargest = arr[i];
			}

		}
		return secondLargest;
	}
}
