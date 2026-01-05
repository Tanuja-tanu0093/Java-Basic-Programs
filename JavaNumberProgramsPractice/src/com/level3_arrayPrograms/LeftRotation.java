package com.level3_arrayPrograms;

public class LeftRotation {

	public static void main(String[] args) {
		int arr[] = { 10, 2, 3, 4, 5 };
		int leftRotation[] = leftRotation(arr);
		for (int i = 0; i <= leftRotation.length - 1; i++) {
			System.out.print(leftRotation[i] + " ");
		}

	}

	public static int[] leftRotation(int arr[])
	{
		int temp=arr[0];
		for(int i=1;i<=arr.length-1;i++)
		{
			arr[i-1]=arr[i];
			
		}
		arr[arr.length-1]=temp;
		return arr;
	}
}
