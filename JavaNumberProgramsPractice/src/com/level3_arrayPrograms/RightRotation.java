package com.level3_arrayPrograms;

import java.util.Scanner;

public class RightRotation {

	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50, 60 };
		int rightRotation[] = rightRotation(arr);
		for (int i = 0; i <= rightRotation.length - 1; i++) {
			System.out.print(rightRotation[i] + " ");
		}

	}

	public static int[] rightRotation(int arr[]) {
		int temp = arr[arr.length - 1];
		for (int i = arr.length - 1; i > 0; i--) {
			arr[i] = arr[i - 1];
		}
		arr[0] = temp;
		return arr;
	}

}
