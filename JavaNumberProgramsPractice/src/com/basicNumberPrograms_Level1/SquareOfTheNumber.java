package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class SquareOfTheNumber {

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number ");
		int number=sc.nextInt();
		System.out.println("The square of the number=  "+number+ "is  :"+findSquareOfNumber(number));
	}
	
	public static int findSquareOfNumber(int num)
	{
		return num*num;
	}
}
