package com.level3_arrayPrograms;

import java.util.Scanner;

public class FirstLargestElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("The largest element in the array is:" + largestElement(arr));

	}

	public static int largestElement(int arr[]) {
		int largest = Integer.MIN_VALUE;
		for (int i = 0; i <= arr.length - 1; i++) {
			if (arr[i] > largest) {
				largest = arr[i];
			}
		}
		return largest;
	}

}
