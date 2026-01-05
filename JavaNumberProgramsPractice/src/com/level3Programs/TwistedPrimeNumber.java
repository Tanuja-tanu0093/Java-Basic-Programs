package com.level3Programs;

import java.util.Scanner;

public class TwistedPrimeNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();

		if (!checkPrimeOrNot(number)) {
			System.out.println("The number is not a Prime Number so \n It cannot be a Twisted Prime Number");
		} else {
			if (checkPrimeOrNot(reverseOfNumber(number))) {
				System.out.println("The number=" + number + " is a  Prime Number &&&   Twisted Prime Number");
			} else {
				System.out.println("The number=" + number + " is not a Twisted Prime Number");
			}
		}
	}

	public static int reverseOfNumber(int num) {
		int reverse = 0;
		while (num > 0) {
			int last_digit = num % 10;
			reverse = reverse * 10 + last_digit;
			num = num / 10;
		}
		return reverse;
	}

	public static boolean checkPrimeOrNot(int reverseNumber) {
		int count = 0;
		for (int i = 1; i <= reverseNumber; i++) {
			if (reverseNumber % i == 0) {
				count++;
			}
		}
		if (count == 2) {
			return true;
		} else {
			return false;
		}
	}

}
