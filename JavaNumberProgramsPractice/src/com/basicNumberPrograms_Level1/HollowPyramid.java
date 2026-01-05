/*
      * 
    *   * 
  *       * 
*           * 
  *       * 
    *   * 
      * 

 */

package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class HollowPyramid {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of rows");
		int rows = sc.nextInt();
		int star = 1;
		int space = rows / 2;

		for (int i = 1; i <= rows; i++) {
			for (int j = 1; j <= space; j++) {
				System.out.print(" " + " ");
			}
			for (int k = 1; k <= star; k++) {
				if (k == 1 || k == star) {
					System.out.print("*" + " ");
				} else {
					System.out.print(" " + " ");
				}
			}
			if (i <= rows / 2) {
				space--;
				star = star + 2;
			} else {
				space++;
				star = star - 2;
			}
			System.out.println();
		}

	}
}
