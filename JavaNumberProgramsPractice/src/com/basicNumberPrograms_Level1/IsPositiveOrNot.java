package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class IsPositiveOrNot {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int number=sc.nextInt();
		if(isPositiveOrNot(number))
		{
			System.out.println("The number="+number+" is Positive Number");
		}
		else
		{
			System.out.println("The number="+number+" is a Negative Number");
		}
		
	}

	
	
	public static boolean isPositiveOrNot(int num)
	{
		if(num>0)
		{
			return true;
		}
		else 
		{
			return false;
		}
		
	}
}
