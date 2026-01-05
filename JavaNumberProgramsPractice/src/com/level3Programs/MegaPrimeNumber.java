package com.level3Programs;

import java.util.Scanner;

public class MegaPrimeNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();

		if (isMegaNumber(number)) {
			System.out.println("The number=  " + number + "is a Mega Number");
		} else {
			System.out.println("The number=  " + number + " is not a Mega Number");
		}

	}

	public static boolean isMegaNumber(int num) {
		while (num > 0) {
			int count = 0;
			int last_digit = num % 10;
			for (int i = 1; i <= last_digit; i++) {
				if (last_digit % i == 0) {
					count++;
				}
			}
			if (count != 2) {
				return false;
			}
			num = num / 10;
		}
		return true;
	}

}
