package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class SwapTwoNumbersWithOutUsingAThirdVariable2 {

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value of a");
		int a=sc.nextInt();
		System.out.println("Enter the value of b");
		int b=sc.nextInt();
		System.out.println("Before Swapping the value of a="+a+"b="+b);
		swappingOfTwoNumbers(a,b);
		
	}
	
	public static void swappingOfTwoNumbers(int a,int b)
	{
	     a=a*b;
	     b=a/b;
	     a=a/b;
	     System.out.println("After Swapping the value of a="+a+"b="+b);
	}
}
