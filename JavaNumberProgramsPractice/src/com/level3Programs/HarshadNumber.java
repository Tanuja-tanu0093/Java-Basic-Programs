package com.level3Programs;

import java.util.Scanner;

public class HarshadNumber {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number");
		int number=sc.nextInt();
		
		int sum_of_digits=sumOfDigits(number);
		if(number%sum_of_digits==0)
		{
			System.out.println("The number="+number+" is a Harshad Number");
		}
		else
		{
			System.out.println("The number="+number+" is not a Harshad Number");
		}
	}
	
	public static int sumOfDigits(int num)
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
