package com.basicStringAndArrayProgramsLevel1;
import java.util.Scanner;
public class SmallestElementInTheArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements into an array");
		for (int i = 0; i <= arr.length - 1; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("The smallest element in the array is:"+smallestElementInTheArray(arr));
	}
	public static int smallestElementInTheArray(int a[])
	{
		int smallest=Integer.MAX_VALUE;
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]<smallest)
			{
				smallest=a[i];
			}
		}
		return smallest;
	}

}
