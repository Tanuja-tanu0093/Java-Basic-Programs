package com.level3_arrayPrograms;

import java.util.Scanner;

public class FindTheIndexOfGivenElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter the value to find an index");
		int number = sc.nextInt();
		findIndex(arr, number);
	}

	public static void findIndex(int arr[], int value) {
		boolean found = false;
		for (int i = 0; i <= arr.length - 1; i++) {
			if (arr[i] == value) {
				System.out.println(i);
				found = true;
				break;
			}

		}
		if (found == false) {
			System.out.println("No such element found");
		}
	}

}
