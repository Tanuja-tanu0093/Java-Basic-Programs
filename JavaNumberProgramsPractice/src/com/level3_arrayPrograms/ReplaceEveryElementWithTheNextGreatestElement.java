package com.level3_arrayPrograms;

import java.util.Scanner;

public class ReplaceEveryElementWithTheNextGreatestElement {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}

		replaceEveryElement(arr);

		for (int i = 0; i <= arr.length - 1; i++) {
			System.out.print(arr[i] + " ");
		}

	}

	public static void replaceEveryElement(int arr[])
	{
		int n=arr.length;
		for(int i=0;i<n-1;i++)
		{
			int max=arr[i+1];
			for(int j=i+1;j<n;j++)
			{
				if(arr[j]>max)
				{
					max=arr[j];
				}
			}
			arr[i]=max;
		}
		arr[n-1]=-1;
	}
}
