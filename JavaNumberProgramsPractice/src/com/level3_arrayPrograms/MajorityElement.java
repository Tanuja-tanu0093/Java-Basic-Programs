package com.level3_arrayPrograms;

import java.util.Scanner;

public class MajorityElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("Majority element in the array=" + majorityElement(arr));
	}

	public static int majorityElement(int arr[]) {
		int majority = arr[0];
		int votes = 1;
		for (int i = 1; i < arr.length; i++) {
			if (votes == 0) {
				votes++;
				majority = arr[i];
			} else if (majority == arr[i]) {
				votes++;

			} else {
				votes--;
			}
		}
		return majority;

	}

}
