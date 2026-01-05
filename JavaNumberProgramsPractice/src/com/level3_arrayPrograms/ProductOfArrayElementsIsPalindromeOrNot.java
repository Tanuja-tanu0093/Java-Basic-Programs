package com.level3_arrayPrograms;

import java.util.Scanner;

public class ProductOfArrayElementsIsPalindromeOrNot {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size=sc.nextInt();
		int arr[]=new int[size]; 
		System.out.println("Enter the array Elements into an array");
		for(int i=0;i<=arr.length-1;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		int product=productOfArrayElements(arr);
		int reverse=reverseOfProduct(product);
		if(product==reverse)
			
		{
			System.out.println("The product of array Elements ="+product+" is a palindrome Number");
		}
		else
		{
			System.out.println("The product of array Elements ="+product+" is not  a palindrome Number");
		}
	}
	
	
	public static int productOfArrayElements(int a[])
	{
		int product=1;
		for(int i=0;i<=a.length-1;i++)
		{
			product=product*a[i];
		}
		return product;
	}
	
	
	
	public static int reverseOfProduct(int product)
	{
		int reverse=0;
		while(product>0)
		{
			int last_digit=product%10;
			reverse=reverse*10+last_digit;
			product=product/10;
		}
		return reverse;
	}

}
