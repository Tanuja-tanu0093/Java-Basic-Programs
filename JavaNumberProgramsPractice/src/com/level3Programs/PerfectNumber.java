package com.level3Programs;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();

		if (sumOfFactorsOfTheNumberOtherThanTheNumber(number) == number) {
			System.out.println("The Number= " + number + " is a Perfect Number");
		} else {
			System.out.println("The Number= " + number + " is Not a Perfect Number");
		}

	}

	public static int sumOfFactorsOfTheNumberOtherThanTheNumber(int num) {
		int sumOfFactors = 0;
		for (int i = 1; i < num; i++) {
			if (num % i == 0) {
				sumOfFactors = sumOfFactors + i;
			}
		}
		return sumOfFactors;
	}
}
