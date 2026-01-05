package com.level3Programs;

import java.util.Scanner;

public class SPYNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();

		if (sumOfDigits(number) == productOfDigits(number)) {
			System.out.println("The Number= " + number + " is a SPY Number");
		} else {
			System.out.println("The Number= " + number + " is Not a SPY Number");
		}
	}

	public static int sumOfDigits(int num) {
		int sumOfDigits = 0;
		while (num > 0) {
			int last_digit = num % 10;
			sumOfDigits = sumOfDigits + last_digit;
			num = num / 10;
		}
		return sumOfDigits;
	}

	public static int productOfDigits(int num) {
		int productOfDigits = 1;
		while (num > 0) {
			int last_digit = num % 10;
			productOfDigits = productOfDigits * last_digit;
			num = num / 10;
		}
		return productOfDigits;
	}

}
