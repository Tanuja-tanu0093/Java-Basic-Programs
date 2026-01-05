package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class PrintTheElementsInReverseOrder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}

		printTheElementsInReverseOrder(arr);
	}

	public static void printTheElementsInReverseOrder(int a[]) {
		System.out.println("The elements in the array in the reverse order are:");
		for (int i = a.length - 1; i >= 0; i--) {
			System.out.println(a[i]);
		}
	}

}
