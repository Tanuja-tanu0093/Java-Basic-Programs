package com.level3_arrayPrograms;

import java.util.Scanner;

public class MergeSortDescendingOrder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}

		int merge[] = mergeSort(arr, size);
		for (int i = 0; i <= merge.length - 1; i++) {
			System.out.print(merge[i] + " ");
		}

	}

	public static int[] mergeSort(int arr[], int numberOfElements) {
		if (numberOfElements < 2) {
			return arr;
		}

		int mid = numberOfElements / 2;
		int leftArr[] = new int[mid];
		int rightArr[] = new int[numberOfElements - mid];
		for (int i = 0; i <= mid - 1; i++) {
			leftArr[i] = arr[i];
		}
		for (int i = mid; i <= numberOfElements - 1; i++) {
			rightArr[i - mid] = arr[i];
		}

		mergeSort(leftArr, mid);
		mergeSort(rightArr, numberOfElements - mid);
		merge(arr, leftArr, rightArr, mid, numberOfElements - mid);

		return arr;
	}

	public static void merge(int arr[], int leftArr[], int rightArr[], int left, int right) {
		int i = 0;
		int j = 0;
		int k = 0;
		while (i < left && j < right)

		{
			if (leftArr[i] >= rightArr[j]) {
				arr[k++] = leftArr[i++];
			} else {
				arr[k++] = rightArr[j++];
			}
		}

		while (i < left) {
			arr[k++] = leftArr[i++];
		}
		while (j < right) {
			arr[k++] = rightArr[j++];
		}
	}

}
