package com.level3_arrayPrograms;

public class FrequencyOfElementsLogic2 {

	public static void main(String[] args) {
		int arr[] = { 2, 4, 6, 2, 6, 6, 3, 6 };
		int visitedArr[] = new int[arr.length];
		int visited = -1;
		for (int i = 0; i <= arr.length - 1; i++) {
			int count = 1;
			for (int j = i + 1; j < arr.length - 1; j++) {
				if (arr[i] == arr[j]) {
					count++;
					visitedArr[j] = visited;
				}
			}

			if (visitedArr[i] != visited) {
				visitedArr[i] = count;
			}
		}
		for (int i = 0; i < visitedArr.length - 1; i++) {
			if (visitedArr[i] != visited) {
				System.out.println(arr[i] + "   " + visitedArr[i]);
			}
		}
	}

}
