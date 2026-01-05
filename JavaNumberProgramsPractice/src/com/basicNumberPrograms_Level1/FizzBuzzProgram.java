package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class FizzBuzzProgram {

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a Number");
		int number=sc.nextInt();
		fizzBuzzProgram(number);
		
	}
	
	
	public static void fizzBuzzProgram(int num)
	{
		if(num%3==0 && num%5==0)
		{
			System.out.println("FizzBuzz");
		}
		else if(num%3==0)
		{
			System.out.println("Fizz");
		}
		else
		{
			System.out.println("Buzz");
		}
	}
}
