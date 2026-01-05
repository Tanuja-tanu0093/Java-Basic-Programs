package com.level3Programs;

import java.util.Scanner;

public class ArmStrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();
		
		if(findExponentialOfEachDigitToTheCountOfDigits(number,countOfDigits(number))==number)
		{
			System.out.println("The number= "+number+" is an ArmStrong Number");
		}
		else
		{
			System.out.println("The number= "+number+" is not an ArmStrong Number");
		}
		System.out.println(findExponentialOfEachDigitToTheCountOfDigits(number,countOfDigits(number)));
		
		
	}

	public static int countOfDigits(int num) {
		int count = 0;
		while (num > 0) {
			count++;
			num = num / 10;
		}
		return count;
	}

	public static int findExponentialOfEachDigitToTheCountOfDigits(int num, int count)

	{
		int sumOfExponential = 0;
		while (num > 0) {
			int last_digit = num % 10;
			int exponential = 1;
			for (int i = 1; i <= count; i++) {
				exponential = exponential * last_digit;
			}
			sumOfExponential = sumOfExponential + exponential;
			num=num/10;
		}
		return sumOfExponential;
	}

}
