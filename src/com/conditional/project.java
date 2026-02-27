package com.conditional;

import java.util.Scanner;

public class project {

	public static void main(String[] args) {
		// Student Admission
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your Age");
		int age = sc.nextInt();

		System.out.println("Enter your Marks");
		int marks = sc.nextInt();

		System.out.println("Enter Your caste(GEN/SC/ST)");
		String caste = sc.next();

		if (age > 18 && age < 25) {

			if (marks >= 60) {

				if (marks >= 85) {

					System.out.println("Admission Granted Under merit list");
				} else if (marks >= 60 && marks <= 85) {

					if (caste.equals(sc) || caste.equals(sc)) {
						System.out.println("Admission Granted Under Reservation Seat");

					} else {
						System.out.println("Admission Granted Under General Seat");
					}
				}
			} else {
				System.out.println("Admission Denied : Marks less then 60");
			}

		} else {
			System.out.println("Admission Denied : Age must be 18 or below 25");
		}

	}
}

