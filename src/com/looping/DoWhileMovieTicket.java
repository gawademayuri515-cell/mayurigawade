package com.looping;

import java.util.Scanner;

public class DoWhileMovieTicket {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		int choice;
		
		String movie="";
		
		int ticketPrice=0;
		
		double balance=1000;
		
		do {
			
			System.out.println("==========MOVIE TICKET SYSTEM===============");
			
			System.out.println("1.Book Ticket");
			System.out.println("2.Check Balance");
			System.out.println("3.Exit");
			
			System.out.println("Enter Your Choice...");
			choice=sc.nextInt();
			
			if (choice==1) {
				
				System.out.println("\nSelect the Movie");
				System.out.println("1.Saiyara(Rs.150)");
				System.out.println("2.Chava(Rs.200)");
				System.out.println("3.Sant Tukaram(Rs.125)");
				System.out.println("4.Pushpa2(Rs.250)");
				
				System.out.println("Enter Movie Choice..");
				int movieChoice=sc.nextInt();
				
				if (movieChoice==1) {
					
					movie="Saiyara";
					ticketPrice=150;
				}
				else if (movieChoice==2) {
					
					movie="Chava";
					ticketPrice=200;
					
					
			}
				else if(movieChoice==3) {
					
					movie="Sant Tukaram";
					ticketPrice=125;
				}
				else if(movieChoice==4)
				{
					movie="Pushpa2";
					ticketPrice=250;
				}
				else
				{
					System.out.println("Invalid Choice..");
					
				}
				
				System.out.println("Enter Number of tickets..");
				int tickets=sc.nextInt();
				
				double totalCost= tickets*ticketPrice;
				
				double remainingBalance=balance-totalCost;
				
				if (totalCost<=balance) {
					System.out.println("Your Tickets Has Been Book Successfully...");
					
					System.out.println("Movie : "+movie);
					System.out.println("Ticket Booked : "+tickets);
					System.out.println("TotalCost : "+totalCost);
					System.out.println("RemainigBalance : "+remainingBalance);
					
				}
				else
				{
					System.out.println("Total Amount require to book Tickets: "+totalCost);
					System.out.println("Insufficient Balance to Book ticket : "+balance);
				}
			}
			
			
			else if (choice==2) {
				System.out.println("Your balance is : "+balance);
			}
			
			else if (choice==3){
				System.out.println("thank you for book ticket...");
			}
			else {
				System.out.println("Invalid choice..");
			}
			
		}
		
		
		while (false);
	}

}
