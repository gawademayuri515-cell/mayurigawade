package com.basic;

import java.util.Scanner;

public class Whileloop {
	
	public static void main(String[] args) {
		//Scanner sc = new Scanner(System.in)
		/* while (true) {
			System.out.println("Enter any number");
			int num=sc.nextInt();
			
			if (num<0) {
				System.out.println("Enter positive number only");
			}
			else
			{
				System.out.println("Your Number is Positive Good , :"+num);
				break;
			}
		}*/
		
		//Nested while loop
		
		int i=1;
		while(i<=10)
		{
			int j=1;
			while(j<=10)
			{
				System.out.println("Ram");
				j++;
			}
			System.out.println("Shyam");
			i++;
		}
	}

}
