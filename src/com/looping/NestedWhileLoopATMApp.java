package com.looping;

import java.util.Scanner;

public class NestedWhileLoopATMApp {
		
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		int pin=1212;
		
		double balance=5000.00;
		
		int attempt=0;
		
		while(attempt<3)
		{
			System.out.println("Enter Your Pin : ");
			int userPin=sc.nextInt();
			
			if (pin==userPin) {
				System.out.println("Login Successfull...");
				int choice=0;
				
				while (choice!=4) {
					
					System.out.println("============ATM MENU============");
					System.out.println("1.Check Balance");
					System.out.println("2.Deposit");
					System.out.println("3.Withdraw");
					System.out.println("EXIT");
					
					System.out.println("Enter Your Choice...");
					choice=sc.nextInt();
					
					if (choice==1) {
						System.out.println("Your balance is :"+balance);
					}
					else if (choice==2) {
						System.out.println("Enter Amount to Deposit");
						int deposit=sc.nextInt();
						
						if (deposit>0) {
							
							balance+=deposit;
							System.out.println("Deposited..After Deposited balance = "+balance);
						}
						else
						{
							System.out.println("Invalid Amount");
						}
					}
					else if (choice==3) {
						System.out.println("Enter Amount to Withdraw");
						int withdraw=sc.nextInt();
						
						if (withdraw>0 && withdraw<=balance) {
							
							balance-=withdraw;
							System.out.println("Withdraw..After Withdraw balance = "+balance);
						}
						else
						{
							System.out.println("Invalid Amount or Insufficient fund");
						}
					}
					else if (choice==4) {
						System.out.println("Thank You For Using ATM...");
					}
					else
					{
						System.out.println("Invalid Choice...");
					}
				}
				break;
			}
			else
			{
				attempt++;
				System.out.println("Account Blocked...Too Many Attempts");
			}
		}
	}
}
