/*
*           * 
  *       *   
    *   *     
      *       
    *   *     
  *       *   
*           * 

 */

package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class XPattern {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of rows");
		int rows=sc.nextInt();
		System.out.println("Enter number of columns");
		int columns=sc.nextInt();
		for(int i=1;i<=rows;i++)
		{
			for(int j=1;j<=columns;j++)
			{
				if(i==j || i+j==rows+1)
				{
					System.out.print("*"+" ");
				}
				else
				{
					System.out.print(" "+" ");
				}
			}
			System.out.println();
		}
		
	}

}
