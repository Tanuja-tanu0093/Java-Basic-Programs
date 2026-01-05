package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class ReverseOfANumber {

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number");
		int number=sc.nextInt();
		System.out.println("Number= "+number+" , Reverse Number= "+reverseOfANumber(number));
		
	}
	
	public static int reverseOfANumber(int num)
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
