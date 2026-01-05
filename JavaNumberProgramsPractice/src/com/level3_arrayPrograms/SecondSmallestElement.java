package com.level3_arrayPrograms;

import java.util.Scanner;

public class SecondSmallestElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elemnets into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("The second Smallest element =" + secondSmallest(arr));
	}

	public static int secondSmallest(int arr[]) {
		int smallest = 0;
		int secondSmallest = 0;
		if (arr[0] < arr[1]) {
			smallest = arr[0];
			secondSmallest = arr[1];
		} else {
			smallest = arr[1];
			secondSmallest = arr[0];
		}

		for (int i = 2; i <= arr.length - 1; i++) {
			if (arr[i] < smallest) {
				secondSmallest = smallest;
				smallest = arr[i];
			} else if (arr[i] < secondSmallest && arr[i] != smallest) {
				secondSmallest = arr[i];
			}
		}
		return secondSmallest;
	}

}
