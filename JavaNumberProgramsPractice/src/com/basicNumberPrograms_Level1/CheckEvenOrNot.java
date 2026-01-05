package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class CheckEvenOrNot {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int number=sc.nextInt();
		if(isEvenOrNot(number))
		{
			System.out.println("The number="+number+" is Even Number");
		}
		else
		{
			System.out.println("Th enumber="+number+" is Not a Even Number");
		}
		
	}
	
	public static boolean isEvenOrNot(int num)
	{
		if(num%2==0)
		{
			return true;
		}
		else
		{
			return false;
		}
	}

}
