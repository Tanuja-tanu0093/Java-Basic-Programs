package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class ProductOfNumbersFromMToN {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter m value");
		int m = sc.nextInt();
		System.out.println("Enter n value");
		int n = sc.nextInt();
		System.out.println(
				"The product of numbers from  M =" + m + " to N=" + n + "is:" + productOfNumbersFromMToN(m, n));

	}

	public static int productOfNumbersFromMToN(int m, int n) {
		int product = 1;
		for (int i = m; i <= n; i++) {
			product = product * i;
		}
		return product;
	}
}
