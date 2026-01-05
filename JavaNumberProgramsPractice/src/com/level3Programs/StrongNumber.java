package com.level3Programs;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();

		if (number == sumOfFactorialOfDigits(number)) {
			System.out.println("The number=" + number + " is a Strong Number");
		} else {
			System.out.println("The number= " + number + " is Not a Strong Number");
		}

	}

	public static int sumOfFactorialOfDigits(int num) {
		int sumOfFactorialOfDigits = 0;
		while (num > 0) {
			int last_digit = num % 10;
			int fact = 1;
			for (int i = 1; i <= last_digit; i++) {
				fact = fact * i;
			}
			sumOfFactorialOfDigits = sumOfFactorialOfDigits + fact;
			num=num/10;
		}
		return sumOfFactorialOfDigits;
	}

}
