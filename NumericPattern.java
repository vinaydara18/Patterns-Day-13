package com.codegnan.patternsexamples;

public class NumericPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int rows=6;
		int num=0;//int columns
		for(int i=1; i<=rows; i++){
			for(int j=1;j<=i;j++) {
				num++;
				System.out.print(" "+num);
			
				
			}
			System.out.println();
		}


	}

}
