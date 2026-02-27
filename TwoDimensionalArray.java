package com.hrytutorials.array;

import java.util.Scanner;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the size of rows");
		int i = scanner.nextInt();
		System.out.println("enter the size of coloumns");
		int j = scanner.nextInt();

		int arr[][] = new int[i][j];
		int sum = 0;
        
        for (int m = 0 ; m<i ; m++ ) {
        	
        	for(int n=0;n<j;n++) {
        	 arr[m][n]= scanner.nextInt();
        	 sum = sum+arr[m][n];
        	}
        }
        for(int m = 0 ; m<i ; m++) {
        	for (int n = 0 ; n<j ; n++) {
        		System.out.print(arr[m][n]+"  ");
        	}
        	 System.out.println();
        }
       System.out.println(sum);
	}

}
