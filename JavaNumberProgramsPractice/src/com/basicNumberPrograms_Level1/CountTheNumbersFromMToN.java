package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class CountTheNumbersFromMToN {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value of M");
		int m=sc.nextInt();
		System.out.println("Enter the value of N");
		int n=sc.nextInt();
		System.out.println("The count of numbers from M to N are:"+countOfTheNumbersFromMToN(m,n));
		
	}
	
	public static int countOfTheNumbersFromMToN(int m,int n)
	{
		int count=0;
		for(int i=m;i<=n;i++)
		{
		    count++;	
		}
		return count;
	}

}
