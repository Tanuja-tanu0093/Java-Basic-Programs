/*
* 
* * 
* * * 
* * * * 
* * * * * 
* * * * * * 
* * * * * * *  
 */


package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class RightAngledTriangle {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of rows");
		int rows = sc.nextInt();

		for (int i = 1; i <= rows; i++) {
			for (int j = 1; j <= i; j++) {

				if (j <= i) {
					System.out.print("*" + " ");
				} else {
					System.out.print(" " + " ");
				}

			}
			System.out.println();

		}
	}
}
