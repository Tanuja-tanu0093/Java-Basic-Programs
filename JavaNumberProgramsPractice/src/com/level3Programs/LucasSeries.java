package com.level3Programs;

import java.util.Scanner;

public class LucasSeries {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();
		int a = 2;
		int b = 1;
		int sum = 0;
		for (int i = 1; i <= number; i++) {
			System.out.println(a);
			sum = a + b;
			a = b;
			b = sum;
		}

	}

}
