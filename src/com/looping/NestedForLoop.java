package com.looping;

public class NestedForLoop {
	
	public static void main(String[] args) {
//		
//		for (int i = 1; i <=4; i++) {
//			
//			for (int j = 1; j <= 3; j++) {
//				
//				System.out.print("* ");
//				
//			}
//			System.out.println();
//			
//		}
		
		for (int i = 1; i <=5; i++) {
			
			for (int j = 1; j <=5; j++) {
				
				if (i==3) {
					System.out.print("# ");
				}
				else
				{
					System.out.print("* ");
				}
				System.out.println();
			}
			
		}
		
		
	}

}
