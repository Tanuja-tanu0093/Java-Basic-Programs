package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class CubeOfTheNumber {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number");
		int number=sc.nextInt();
		System.out.println("The cube of the number= "+number+" is: "+findCubeOfNumber(number));
	}
	
	public static int findCubeOfNumber(int num)
	{
		return num*num*num;
	}

}
