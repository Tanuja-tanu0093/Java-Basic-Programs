package com.level3_arrayPrograms;

import java.util.Scanner;

public class ReverseOfAnArray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("The original Array");
		for (int i = 0; i <= arr.length - 1; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println("Reverse Of An Array");
		int reverseArray[] = reverseOfAnArray(arr);
		for (int i = 0; i <= reverseArray.length - 1; i++) {
			System.out.print(reverseArray[i] + " ");
		}

	}

	public static int[] reverseOfAnArray(int arr[]) {
		int i = 0;
		int j = arr.length - 1;
		while (i < j) {
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			i++;
			j--;
		}

		return arr;
	}
}
