package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class PrintingTheNumbersFromMToN {
	
	public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter m value");
			int m=sc.nextInt();
			System.out.println("Enter n value");
			int n=sc.nextInt();
			printTheElementsFromMToN(m,n) ;
			
		}
	
	
	public static void printTheElementsFromMToN(int m,int n)
	{

		
		
		System.out.println(" The elements from m="+m +" to n ="+n+"are:" );
		for(int i=m;i<=n;i++)
		{
			System.out.println(i);
		}
	}

}
