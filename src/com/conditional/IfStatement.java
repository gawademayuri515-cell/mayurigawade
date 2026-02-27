package com.conditional;

import java.util.Scanner;

public class IfStatement {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your age : ");
		
		int age=sc.nextInt();
		
		if (age<18) {
			System.out.println("You are child");
		}
		
		if (age>18 && age<40) {
			System.out.println("you are younger");
		}
		
		
	}

}
