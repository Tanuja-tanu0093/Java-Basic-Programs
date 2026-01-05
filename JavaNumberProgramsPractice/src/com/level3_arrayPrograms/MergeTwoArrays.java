package com.level3_arrayPrograms;

public class MergeTwoArrays {

	public static void main(String[] args) {
		int arr[] = { 10, 30, 50, 70, 20, 20 };
		int brr[] = { 20, 40, 60, 80, 50 };
		int mergingOfTwoArrays[] = mergingOfTwoArrays(arr, brr);
		for (int i = 0; i <= mergingOfTwoArrays.length - 1; i++) {
			System.out.print(mergingOfTwoArrays[i] + " ");
		}

	}

	public static int[] mergingOfTwoArrays(int arr[], int brr[]) {
		int c[] = new int[arr.length + brr.length];
		for (int i = 0; i <= arr.length - 1; i++) {
			c[i] = arr[i];
		}
		for (int i = 0; i <= brr.length - 1; i++) {
			c[i + arr.length] = brr[i];
		}

		return c;
	}
}
