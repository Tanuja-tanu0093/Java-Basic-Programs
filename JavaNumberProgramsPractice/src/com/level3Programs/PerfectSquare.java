package com.level3Programs;

import java.util.Scanner;

public class PerfectSquare {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();

		for (int i = 1; i <= number / 2 + 1; i++) {
			if (i * i == number) {
				System.out.println("The number=" + number + " is a Perfect square");
				break;
			} else if (i * i > number) {
				System.out.println("The number=" + number + " is not a Perfect Square");
				break;
			}

		}
	}

}
