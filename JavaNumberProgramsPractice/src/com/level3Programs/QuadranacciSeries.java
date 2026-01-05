package com.level3Programs;

import java.util.Scanner;

public class QuadranacciSeries {

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number");
		int number=sc.nextInt();
		int a=0;
		int b=1;
		int c=1;
		int d=1;
		int sum=0;
		for(int i=1;i<=number;i++)
		{
			System.out.println(a);
			sum=a+b+c+d;
			a=b;
			b=c;
			c=d;
			d=sum;
		}
		
	}
}
