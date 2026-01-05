package com.level3_arrayPrograms;

import java.util.Scanner;

public class FindTheMissingElementFromTheArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size upto how many elements do you want to take  ");
		int size = sc.nextInt();
		int arr[] = new int[size - 1];
		System.out.println("Enter the elements in an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}
		int sum = sumOfElements(arr);
		int sumOfNumbers = size * (size + 1) / 2;
		int missingNumber = sumOfNumbers - sum;
		System.out.println("Missing number" + missingNumber);

	}

	public static int sumOfElements(int arr[]) {
		int sum = 0;
		for (int i = 0; i <= arr.length - 1; i++) {
			sum = sum + arr[i];
		}
		return sum;
	}
}
