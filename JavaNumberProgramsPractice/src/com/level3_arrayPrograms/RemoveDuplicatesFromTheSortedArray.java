package com.level3_arrayPrograms;

import java.util.Scanner;

public class RemoveDuplicatesFromTheSortedArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("Before removing duplicates");
		for (int i = 0; i <= arr.length - 1; i++) {
			System.out.print(arr[i] + " ");
		}
		int sortedArray[] = sortingArray(arr);
		int rd = removeDuplicates(sortedArray);
		System.out.println("After removal of duplicates");
		System.out.println();
		for (int i = 0; i <= rd - 1; i++) {
			System.out.print(sortedArray[i] + " ");
		}
	}

	public static int[] sortingArray(int arr[]) {
		int n = arr.length;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		return arr;
	}

	public static int removeDuplicates(int arr[]) {
		int rd = 0;
		arr[rd] = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[rd] != arr[i]) {
				rd++;
				arr[rd] = arr[i];
			}
		}
		return rd + 1;
	}

}
