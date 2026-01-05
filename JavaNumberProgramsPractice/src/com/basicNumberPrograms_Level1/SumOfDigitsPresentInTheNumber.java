package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class SumOfDigitsPresentInTheNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number");
		int number=sc.nextInt();
		System.out.println("The sum of digits in the number= "+number+" is: "+sumOfDigitsInTheNumber(number));
}
	
	public static int sumOfDigitsInTheNumber(int num)
	{
		int sumOfDigits=0;
		while(num>0)
		{
			int last_digit=num%10;
			sumOfDigits=sumOfDigits+last_digit;
			num=num/10;
			
		}
		return sumOfDigits;
	}
}
