package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class SumOfNumbersFromMToN {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter m value");
		int m=sc.nextInt();
		System.out.println("Enter n value");
		int n=sc.nextInt();
		System.out.println("The sum of numbers from  m="+m+" to n="+n +"is:"+sumOfElementsFromMToN(m,n) );
		
	}
	
	
	public static int sumOfElementsFromMToN(int m,int n)
	{
		int sum=0;
		for(int i=m;i<=n;i++)
		{
			sum=sum+i;
		}
		return sum;
	}

}
