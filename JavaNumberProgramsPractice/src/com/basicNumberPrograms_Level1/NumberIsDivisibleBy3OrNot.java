package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class NumberIsDivisibleBy3OrNot {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to check whether the number is divisible by 3 or not");
		int number=sc.nextInt();
		if(isDivisibleBy3(number))
		{
			System.out.println("The number="+number+" is divisible by 3");
		}
		else
		{
			System.out.println("The number="+number+" is not divisible by 3");
		}
		
	}
	
	
	public static boolean isDivisibleBy3(int num)
	{
		if(num%3==0)
		{
			return true;
		}
		else
		{
			return false;
		}
	}

}
