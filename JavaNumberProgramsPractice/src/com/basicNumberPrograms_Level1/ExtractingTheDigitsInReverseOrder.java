package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class ExtractingTheDigitsInReverseOrder {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int number=sc.nextInt();
		printTheDigitsInTheReverseOrder(number);
	      
	}
	
	public static void printTheDigitsInTheReverseOrder(int num)
	{
		System.out.println("The digits in the number in the reverse order ");
		while(num>0)
		{
			int last_digit=num%10;
			System.out.print(last_digit+" ");
			num=num/10;
		}
	}

}
