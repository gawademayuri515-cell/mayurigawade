package com.conditional;

import java.util.Scanner;

public class ElseifStatement {
	
//		public static void main(String[] args) {
//			
//			Scanner sc=new Scanner(System.in);
////			
//			System.out.println("Enter your Marks");
//			double marks =sc.nextDouble();
//			
//			if (marks >= 90) {
//				
//				System.out.println("Grade A");
//				
//			}
//			else if(marks <=90 && marks >=75) {
//				
//				System.out.println("Grade B");
//			}
//			else if(marks <=75 && marks >=55) {
//				
//				System.out.println("Grade C");
//			}
//			else if(marks <=55 && marks >=35) {
//				
//				System.out.println("Grade D");
//			}
//			else {
//				System.out.println("Failed");
//			}
//		}
	
	
//	
//		public static void main(String[] args) {
//			
//			Scanner sc=new Scanner(System.in);
//			
//			System.out.println("Enter your day");
//			int day=sc.nextInt();
//			
//			if (day==1) {
//				
//				System.out.println("Monday");
//			}
//			else if(day==2) {
//				
//				System.out.println("Tuesday");
//			}
//			else if(day==3) {
//				
//				System.out.println("Wednesday");
//			}
//			else if(day==4) {
//				
//				System.out.println("Thursday");
//			}
//			else if(day==5) {
//				
//				System.out.println("Friday");
//			}
//			else if(day==6) {
//	
//				System.out.println("Saturday");
//			}
//			else { 
//	
//				System.out.println("Sunday");
//			}
//			
//		}
	
		public static void main(String[] args) {
			
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter Your Income");
			double income =sc.nextDouble();
			
			if (income > 1000000) {
				
				System.out.println("30% Tax");
				
			}
			else if(income <= 1000000 && income >=500000)
			{
				System.out.println("20% Tax");
			}
			else if(income <= 50000 && income >= 200000)
			{
				System.out.println("10% Tax");
			}
			else
			{
				System.out.println("No Tax");
			}
		}
}
