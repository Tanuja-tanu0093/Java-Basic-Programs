package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class PrintTheDuplicateElementsInAnArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int size = sc.nextInt();

        int arr[] = new int[size];
        System.out.println("Enter the elements into the array:");
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        printAllTheDuplicateElements(arr);
    }

    public static void printAllTheDuplicateElements(int a[]) {
        System.out.println("The duplicate elements in an array are:");
        for(int i=0;i<=a.length-1;i++)
        {
        	for(int j=i+1;j<=a.length-1;j++)

        		
        	{
        		if(a[i]==a[j])
        		{
        			System.out.println(a[i]);
        		}
        	}
        }
      
    }
}
