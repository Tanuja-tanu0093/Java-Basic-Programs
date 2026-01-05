package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class CountTheNumberOfElementsInTheArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  the size of the array");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter the elements into an array");
		
		for(int i=0;i<=arr.length-1;i++ )
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("The count of elements in an array is:"+countOfElementsInAnArray(arr));
	}
	public static int countOfElementsInAnArray(int arr[])
	{
		int count=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			count++;
		}
		return count;
	}

}
