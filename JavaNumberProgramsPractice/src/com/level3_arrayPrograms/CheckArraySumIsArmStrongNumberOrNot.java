package com.level3_arrayPrograms;

import java.util.Scanner;

public class CheckArraySumIsArmStrongNumberOrNot {
	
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
		
		int sumOfArrayElements=findTheSumOfElementsInAnArray(arr);
		int count=findCountOfSum(sumOfArrayElements);
		int sum=sumOfExponentialDigits(count,sumOfArrayElements);
		if(sumOfArrayElements==sum)
		{
			System.out.println("sum of Array elements ="+sumOfArrayElements+" is an Arm Strong Number");
		}
		else
		{
			System.out.println("sum of Array elements ="+sumOfArrayElements+" is  not an Arm Strong Number");
		}
					
	}
	
	public static int findTheSumOfElementsInAnArray(int a[])
	{
		int sum=0;
		for(int i=0;i<=a.length-1;i++)
		{
			sum=sum+a[i];
		}
		return sum;
	}
	
	public static int findCountOfSum(int sum)
	{
		int count=0;
		while(sum>0)
		{
			count++;
			sum=sum/10;
		}
		return count;
		
	}
	
	public static int sumOfExponentialDigits(int count,int sum)
	{
		int sumOfAllExponentialDigits=0;
		while(sum>0)
		{
			int last_digit=sum%10;
			int exponential=1;
			for(int i=1;i<=count;i++)
			{
				exponential=exponential*last_digit;
			}
			sumOfAllExponentialDigits=sumOfAllExponentialDigits+exponential;
			sum=sum/10;
			
		}
		
		return  sumOfAllExponentialDigits;
	}
	
	
	

}
