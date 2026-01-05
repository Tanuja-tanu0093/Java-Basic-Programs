package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class FibonacciSeries {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("How many fibonacci numbers do you want");
		int number=sc.nextInt();
		int num1=0;
		int num2=1;
		int sum=0;
		    for(int i=1;i<=number;i++)
		    {
			sum=num1+num2;
			num1=num2;
			System.out.println(num1);
			num2=sum;
			
			
		}
	
	}}


