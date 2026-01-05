package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class ReverseAString {

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.next();
		
		printTheStringInTheReverseOrder(s);
		
	}
	
	public static void printTheStringInTheReverseOrder(String s)
	{
		System.out.println("The reverse order of the string is:");
		for(int i=s.length()-1;i>=0;i--)
		{
			System.out.print(s.charAt(i)+" ");
		}
	}
}
