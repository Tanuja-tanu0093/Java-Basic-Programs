package com.level3Programs;

import java.util.Scanner;

public class LargestAndSmallestDigitInTheNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int number = sc.nextInt();
		int smallest = 9;
		int largest = 0;
		int temp = number;
		while (number > 0) {
			int last_digit = number % 10;
			if (last_digit > largest) {
				largest = last_digit;
			}
			if (last_digit < smallest) {
				smallest = last_digit;
			}
			number = number / 10;
		}
		System.out.println("The smallest digit=" + smallest);
		System.out.println("The largest digit=" + largest);

	}

}
