package com.level3_arrayPrograms;

import java.util.Scanner;

public class DivideTheArrayIntoTwoHalves {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}
		// splittingArray(arr);
		divideTheArrayIntoTwoHalves(arr);

	}

	public static void divideTheArrayIntoTwoHalves(int arr[]) {
		int n = arr.length;
		int first = n / 2;

		System.out.println("First half of array");
		for (int i = 0; i <= first - 1; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println("second Half of array");
		for (int i = first; i <= n - 1; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}

//	public static void splittingArray(int arr[]) {
//		int left = 0;
//		int right = arr.length;
//		int mid = (right - left) / 2;
//		for (int i = 0; i <= mid - 1; i++) {
//			System.out.print(arr[i] + " ");
//		}
//		for (int i = mid + 1; i <= right - 1; i++) {
//			System.out.print(arr[i] + " ");
//		}
//	}
//}
