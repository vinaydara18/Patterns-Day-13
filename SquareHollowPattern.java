package com.codegnan.patternsexamples;

public class SquareHollowPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			int rows=6;
			for(int i=0;i<rows;i++) {
				
				int columns=6;
				for(int j=0;j<columns;j++) {
					if(i == 0 || i == rows-1|| j == 0 || j == rows-1) {
					    System.out.print("*");
					}else {
						System.out.print(" ");
					}
				}
	            System.out.println();
			}

	}

}
