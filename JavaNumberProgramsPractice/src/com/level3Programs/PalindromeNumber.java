package com.level3Programs;

import java.util.Scanner;

public class PalindromeNumber {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number");
		int number=sc.nextInt();
		
		if(number==reverseOfNumber(number))
		{
			System.out.println("The number= "+number+" is a Palindrome Number");
		}
		else
		{
			System.out.println("The  number= "+number+" is not a Palindrome Number");
		}
	}
	
	public static int reverseOfNumber(int num)
	{
		int reverse=0;
		while(num>0)
		{
			int last_digit=num%10;
			reverse=reverse*10+last_digit;
			num=num/10;
		}
		return reverse;
	}

}
