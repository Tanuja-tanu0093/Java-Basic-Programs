package com.level3_arrayPrograms;

import java.util.Scanner;

public class FirstSmallestElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("The snallest element is:" + smallestElement(arr));
	}

	public static int smallestElement(int arr[]) {
		int smallest = Integer.MAX_VALUE;
		for (int i = 0; i <= arr.length - 1; i++) {
			if (arr[i] < smallest) {
				smallest = arr[i];
			}
		}
		return smallest;
	}

}
