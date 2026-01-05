package com.level3Programs;

import java.util.Scanner;

public class MagicNumberByUsingRecursion {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();
		int result = magicNumber(number);
		if (result == 1) {
			System.out.println("The number= " + number + " is a Magic Number");
		} else {
			System.out.println("The number= " + number + " is not a Magic Number");
		}

	}

	public static int magicNumber(int num) {
		
		if(num<10)
		{
			return num;
		}
		int sumOfDigits = 0;
		while (num > 0) {
			int last_digit = num % 10;
			sumOfDigits = sumOfDigits + last_digit;
			num = num / 10;
		}
		return magicNumber(sumOfDigits);

	}
}