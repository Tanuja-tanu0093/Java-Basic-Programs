package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class PrintElementsInTheEvenIndexes {
	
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
		printTheElementsInTheEvenIndexes(arr);
		
	}
	
	public static void printTheElementsInTheEvenIndexes(int a[])
	{
		System.out.println("The elements in the even indexes are:");
		for(int i=0;i<=a.length-1;i++)
		{
			if(i%2==0)
			{
				System.out.println(a[i]);
			}
		}
	}
	

}
