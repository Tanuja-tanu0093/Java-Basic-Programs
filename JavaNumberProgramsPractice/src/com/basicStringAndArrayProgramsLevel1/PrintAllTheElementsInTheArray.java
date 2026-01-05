package com.basicStringAndArrayProgramsLevel1;
import java.util.Scanner;
public class PrintAllTheElementsInTheArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		System.out.println("Enter the Elements into an array");
		int arr[] = new int[size];
		for (int i = 0; i <= arr.length-1; i++) {
			arr[i] = sc.nextInt();
		}
		printAllTheElementsInAnArray(arr);
	}
	public static void printAllTheElementsInAnArray(int a[])
	{
		System.out.println("The Elements in the array are:");
		for (int i = 0; i <= a.length - 1; i++) {
			System.out.println(a[i]);
		}
	}
}
