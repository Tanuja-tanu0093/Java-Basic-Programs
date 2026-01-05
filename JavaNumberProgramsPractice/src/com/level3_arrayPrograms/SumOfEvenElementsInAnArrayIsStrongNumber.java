package com.level3_arrayPrograms;

import java.util.Scanner;

public class SumOfEvenElementsInAnArrayIsStrongNumber {

	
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
		
		int sum=sumOfEvenElements(arr);
		int sumOfFactorial=sumOfFactorialOfSum(sum);
		if(sum==sumOfFactorial)
		{
			System.out.println("The sum of even elements= "+sum+" is a Strong Number");
		}
		else
		{
			System.out.println("The sum of even Elements = "+sum +" is not a strong number");
		}
}
	
	
	public static int sumOfEvenElements(int a[])
	{
		int sum=0;
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]%2==0)
			{
				sum=sum+a[i];
			}
		}
		return sum;
	}
	
	
	public static int  sumOfFactorialOfSum(int sum)
	{
		int sumOfFactorial=0;
		while(sum>0)
		{
			int last_digit=sum%10;
			int fact=1;
			for(int i=1;i<=last_digit;i++)
			{
				fact=fact*i;
			}
			sumOfFactorial=sumOfFactorial+fact;
			sum=sum/10;
		}
		return sumOfFactorial;
		
	}
}
