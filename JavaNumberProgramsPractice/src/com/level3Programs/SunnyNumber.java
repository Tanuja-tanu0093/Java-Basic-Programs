package com.level3Programs;

import java.util.Scanner;

public class SunnyNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();
		int num = number + 1;
		for (int i = 1; i <= num / 2 + 1; i++) {
			if (i * i == num) {
				System.out.println("The number= " + number + "is a Sunny Number");
				break;
			} else  if(i*i>num){
				System.out.println("The number= " + number + "is not a Sunny Number");
				break;
			}
		}
	}

}
