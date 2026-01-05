package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class SumOfAllElementsInAnArray {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter the elements into an array");
		for(int i=0;i<=arr.length-1;i++)
		{
			 arr[i]=sc.nextInt();
			
		}
		System.out.println("Sumof elements in array is:"+sumOfElementsInTheArray(arr));
	}
	
	public static int sumOfElementsInTheArray(int a[])
	{
		int sumOfElements=0;
		for(int i=0;i<=a.length-1;i++)
		{
			sumOfElements=sumOfElements+a[i];
		}
		return sumOfElements;
	}

}
