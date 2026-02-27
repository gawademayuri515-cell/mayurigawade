package com.conditional;

import java.util.Scanner;

public class IFelseStatement {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter any Number");
		int num=sc.nextInt();
		
		if( num % 2 == 0) {
			
			System.out.println("Even Number");
		}
		else
		{
			System.out.println("Odd Number");
		}
	}
	

	
//	public static void main(String[] args) {
//		
//		Scanner sc=new Scanner(System.in);
//		
//		double bankBalance = 4000.00;
//		
//		System.out.println("Enter amount");
//		
//		double amount = sc.nextDouble();
//		
//		if (amount<= bankBalance) {
//			
//			bankBalance -= amount;
//			System.out.println("Remaining balance");
//		}
//		else {
//			System.out.println("Insufficient Balance");
//		}
//		
//	}

}
