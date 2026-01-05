package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class CountTheDigitsInTheNumber {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number");
		int number=sc.nextInt();
		System.out.println("The number of digits present in the number="+number + " are:"+countTheDigitsInTheNumber(number));
		
	}

	
	public static int countTheDigitsInTheNumber(int num)
	{
		int count=0;
		while(num>0)
		{		
			count++;
			num=num/10;
		}
		return count;
	}
}
