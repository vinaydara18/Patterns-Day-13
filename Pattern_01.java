package com.codegnan.patternsexamples;

public class Pattern_01 {

	public static void main(String[] args) {
		int rows=5,columns=5;
		//outer for loop for rows.
		for (int i=0;i<columns;i++) {
			//inner for loop for columns
			for(int j=1;j<rows-i;j++) {
				System.out.print("* ");
				//System.out.print((char)(96+j)+ " ");//print the columns for *
				//System.out.print((6-i)+" ");
				//System.out.print(j+" ");
				//System.out.print((6-j)+" ");
				//System.out.print((char)(96+i)+" ");
			}
			System.out.println();//move to the next row
		}
		

	}

}
