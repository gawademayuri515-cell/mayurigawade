package com.conditional;

import java.util.Scanner;

public class NestedIF {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Your ProductPrice");
		int ProductPrice=sc.nextInt();
		
		boolean isPrimeUser=true;
		
		if (ProductPrice > 500) {
			
			if (isPrimeUser) {
				
				System.out.println("10% discount");
				
			}
			else
			{
				System.out.println("5% discount applied");
			}
		}
		else
		{
			System.out.println("No Discount Available");
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	public static void main(String[] args) {
//
//		Scanner sc = new Scanner(System.in);
//
//		double balance = 10000.00;
//
//		System.out.println("Enter your WithDraw Amount");
//		int amount = sc.nextInt();
//
//		if (amount >= 0) {
//
//			if (amount <= balance) {
//
//				balance -= amount;
//				System.out.println("Withdraw Success :" + balance);
//			} else {
//				System.out.println("Insufficient Balance");
//			}
//
//		} else {
//			System.out.println("Invalid Amount");
//		}
//	}

	// public static void main(String[] args) {

//			Scanner sc=new Scanner(System.in);
//			
//			System.out.println("Enter Your Marks");
//			int marks=sc.nextInt();
//			
//			if (marks>=35) {
//				
//				if (marks>=75) {
//					
//					System.out.println("Distinction");
//					
//				}
//				else if(marks<=75 && marks>=60)
//				{
//					System.out.println("First Class");
//				}
//				else
//				{
//					System.out.println("Pass");
//				}
//			}
//			else
//			{
//				System.out.println("Fail");
//			}
//		}
}
