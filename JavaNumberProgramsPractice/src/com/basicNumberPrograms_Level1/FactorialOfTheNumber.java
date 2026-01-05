package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class FactorialOfTheNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number to find The Factorial ");
		int number=sc.nextInt();
		System.out.println("The factorial of the number= "+number+"is: "+findFactorialOfNumber(number));
	}
	
	public static int findFactorialOfNumber(int num)
	{
		int fact=1;
		for(int i=1;i<=num;i++)
		{
			fact=fact*i;
		}
		return fact;
	}
}
