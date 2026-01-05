package com.level3Programs;

import java.util.Scanner;

public class AutomorphicNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int number = sc.nextInt();
		int square = squareOfNumber(number);
		int count = countOfNumber(number);
		int lastDigits = extractTheLastDigits(square, count);
		if (lastDigits == number) {
			System.out.println("The number = " + number + " is an Automorphic Number");
		} else {
			System.out.println("The number= " + number + " is not an Automorphic Number");
		}

	}

	public static int squareOfNumber(int num) {
		return num * num;
	}

	public static int extractTheLastDigits(int square, int count) {
		int divisor = 1;
		for (int i = 1; i <= count; i++) {
			divisor = divisor * 10;
		}
		return square % divisor;
	}

	public static int countOfNumber(int num) {
		int count = 0;
		while (num > 0) {
			count++;
			num = num / 10;
		}
		return count;
	}
}
