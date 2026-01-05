package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class ProductOfDigitsInTheNumber {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number");
		int number=sc.nextInt();
		System.out.println("The product of digits in the number="+number+" is:"+productOfDigitsInTheNumber(number));
		

}
	
	public static int productOfDigitsInTheNumber(int num)
	{
		int productOfDigits=1;
		while(num>0)
		{
			int last_digit=num%10;
			productOfDigits=productOfDigits*last_digit;
			num=num/10;
		}
		return productOfDigits;
	}
}
