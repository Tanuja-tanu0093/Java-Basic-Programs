package com.level3_arrayPrograms;

import java.util.Scanner;

public class SumOfAllOddElementsIsArmStrongNumberOrNot {
	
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
		
		int sum=sumOfOddElements(arr);
		int count=countOfSum(sum);
		int sumOfExponential=findTheExponentialOfSum(count,sum);
		if(sumOfExponential==sum)
		{
			System.out.println("The sum of odd numbers in the array = "+ sum+" is an ARMSTRONG NUMBER");
		}
		else
		{
			System.out.println("The sum of odd numbers in the array = "+ sum+" is  not  an ARMSTRONG NUMBER");

		}
	}
	
	public static int sumOfOddElements(int a[])
	{
		int sum=0;
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]%2==1)
			{
				sum=sum+a[i];
			}
		}
		return sum;
	}
	
	public static int countOfSum(int sum)
	{
		int count=0;
		while(sum>0)
		{
			count++;
			sum=sum/10;
		}
		return count;
	}
	
	
	public static int findTheExponentialOfSum(int count,int sum)
	{
		int sumOfExponential=0;
		while(sum>0)
		{
			int last_digit=sum%10;
			int exponential=1;
			for(int i=1;i<=count;i++)
			{
				exponential=exponential*last_digit;
			}
			sumOfExponential=sumOfExponential+exponential;
			sum=sum/10;
		}
		
		return sumOfExponential;
	}
	

}
