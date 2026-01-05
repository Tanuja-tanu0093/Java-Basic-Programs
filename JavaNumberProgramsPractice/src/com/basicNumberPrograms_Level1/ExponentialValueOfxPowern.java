package com.basicNumberPrograms_Level1;

import java.util.Scanner;

public class ExponentialValueOfxPowern {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Base value");
		int base=sc.nextInt();
		System.out.println("Enter the Power value");
		int power=sc.nextInt();
		System.out.println("The exponential value of base= "+base+" and power= "+power+" is:"+findExponentialValueOfBaseToThePowerValue(base,power));
	}
	public static int findExponentialValueOfBaseToThePowerValue(int base,int power)
	{
		int exponential_value=1;
		for(int i=1;i<=power;i++)
		{
			exponential_value=exponential_value*base;
			
		}
		 return exponential_value;
	}

}
