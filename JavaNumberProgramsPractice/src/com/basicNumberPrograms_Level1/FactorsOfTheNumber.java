package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class FactorsOfTheNumber {

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to find the factors ");
		int number=sc.nextInt();
		printFactorsOfNumber(number);
	}
	
	public static void printFactorsOfNumber(int num)
	{
		System.out.println("The factors of the number ="+num+" are:");
		
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				System.out.println(i);
			}
		}
	}
}
