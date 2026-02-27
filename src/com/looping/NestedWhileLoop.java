package com.looping;

public class NestedWhileLoop {
	
	public static void main(String[] args) {
		
		int i=1;
		while (i<=10) {
			int j=2;
			while (j<=30) {
				System.out.print(i*j+"\t");
				j++;
			}
		
		System.out.println();
		i++;
		}
		
	}

}
