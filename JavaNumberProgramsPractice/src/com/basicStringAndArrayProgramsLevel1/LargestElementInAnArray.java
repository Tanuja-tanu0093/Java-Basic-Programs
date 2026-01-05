package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class LargestElementInAnArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("The largest element in the array is:" + largestElementInTheArray(arr));
	}

	public static int largestElementInTheArray(int a[]) {
		int largest = Integer.MIN_VALUE;
		for (int i = 0; i <= a.length - 1; i++) {
			if (a[i] > largest) {
				largest = a[i];
			}
		}
		return largest;
	}

}
