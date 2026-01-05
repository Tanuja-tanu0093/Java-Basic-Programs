package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class FindingQuotiesntAndRemainder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find the quotiesnt and remainder");
		int number = sc.nextInt();
		System.out.println("The quotient of the number =" + number + " is:" + findQuotient(number));
		System.out.println("The remainder of the number=" + number + " is:" + findRemainder(number));

	}

	public static int findRemainder(int num)

	{
		return num % 10;
	}

	public static int findQuotient(int num) {
		return num / 10;
	}

}
