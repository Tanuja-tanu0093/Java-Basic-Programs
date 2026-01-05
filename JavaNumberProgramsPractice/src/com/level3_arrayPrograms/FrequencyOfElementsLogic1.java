package com.level3_arrayPrograms;

public class FrequencyOfElementsLogic1 {
	public static void main(String[] args) {
		int arr[] = { 1, 2, 1, 4, 2, 2, 1, 1 };
		frequencyOfElement(arr);
	}

	public static void frequencyOfElement(int arr[]) {
		boolean visited[] = new boolean[arr.length];
		for (int i = 0; i <= arr.length - 1; i++) {
			if (visited[i]) {
				continue;
			}
			int count = 1;
			for (int j = i + 1; j <= arr.length - 1; j++) {
				if (arr[i] == arr[j]) {
					count++;
					visited[j] = true;
				}
			}

			System.out.println(arr[i] + "------>" + count);
		}
	}
}
