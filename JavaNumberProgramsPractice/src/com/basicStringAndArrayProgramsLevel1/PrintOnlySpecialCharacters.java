package com.basicStringAndArrayProgramsLevel1;

import java.util.Scanner;

public class PrintOnlySpecialCharacters {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String s = sc.next();
		printOnlySpecialCharacters(s);
	}
	public static void printOnlySpecialCharacters(String s)
	{
		for(int i=0;i<=s.length()-1;i++)
		{
			char ch=s.charAt(i);
			if(!Character.isLetterOrDigit(ch)&& !Character.isWhitespace(ch))
			{
				System.out.println(ch);
			}
		}
	}
}
