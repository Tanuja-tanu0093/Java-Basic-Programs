package com.level3Programs;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();
		int square= squareOfNumber(number);
		int sum=sumOfDigitsInSquare(square);
		if (number==sum) {
			System.out.println("The number= " + number + "is a Neon Number");
		} else {
			System.out.println("The number= " + number + " is not a Neon Number");
		}

	}

	public static int squareOfNumber(int num) {
		return num * num;
	}

	public static int sumOfDigitsInSquare(int square) {
		int sum = 0;
		while (square > 0) {
			int last_digit = square % 10;
			sum = sum + last_digit;
			square = square / 10;

		}
		return sum;
	}
}
