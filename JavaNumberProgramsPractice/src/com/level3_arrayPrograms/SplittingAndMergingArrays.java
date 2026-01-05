package com.level3_arrayPrograms;

public class SplittingAndMergingArrays {

	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
		System.out.println("First half");
		int firstHalf[] = firstHalfArray(arr);
		for (int i = 0; i <= firstHalf.length - 1; i++) {
			System.out.print(firstHalf[i] + " ");
		}

		System.out.println("-----------********************-------------------------------------");
		System.out.println("First half");
		int secondHalf[] = secondHalfArray(arr);
		for (int i = 0; i <= secondHalf.length - 1; i++) {
			System.out.print(secondHalf[i] + " ");
		}

		System.out.println("-----------********************-------------------------------------");

		System.out.println("Merging of the above two arrays");
		int mergedArray[] = mergingOfTwoHalves(firstHalf, secondHalf);
		for (int i = 0; i <= mergedArray.length - 1; i++) {
			System.out.print(mergedArray[i] + " ");
		}

	}

	public static int[] firstHalfArray(int arr[]) {
		int n = arr.length;
		int mid = n / 2;
		int firstHalf[] = new int[mid];
		for (int i = 0; i <= mid - 1; i++) {
			firstHalf[i] = arr[i];
		}
		return firstHalf;
	}

	public static int[] secondHalfArray(int arr[]) {
		int n = arr.length;
		int mid = n / 2;
		int secondHalf[] = new int[n - mid];
		for (int i = mid; i <= n - 1; i++) {
			secondHalf[i-mid] = arr[i];
		}
		return secondHalf;
	}

	public static int[] mergingOfTwoHalves(int first[], int second[]) {
		int c[] = new int[first.length + second.length];
		for (int i = 0; i <= first.length - 1; i++) {
			c[i] = first[i];
		}
		for (int i = 0; i <= second.length - 1; i++) {
			c[i + first.length] = second[i];
		}
		return c;
	}
}
