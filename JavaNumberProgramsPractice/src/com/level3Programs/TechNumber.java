package com.level3Programs;

import java.util.Scanner;

public class TechNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();
		if (number == extractIntoTwoHalves(squareOfNumber(number), countOfDigits(squareOfNumber(number)))) {
			System.out.println("The number= " + number + " is a Tech number");
		} else {
			System.out.println("The number= " + number + " is not a Tech Number");
		}

	}

	public static int squareOfNumber(int num) {
		return num * num;
	}

	public static int countOfDigits(int square) {
		int count = 0;

		while (square > 0) {
			count++;
			square = square / 10;
		}
		return count;
	}

	public static int extractIntoTwoHalves(int square, int count) {
		int divisor = 1;
		if (count % 2 == 0) {
			for (int i = 1; i <= count / 2; i++) {
				divisor = divisor * 10;
			}

		}
		int first_half = square / divisor;
		int second_half = square % divisor;
		return first_half + second_half;
	}

}
