package com.hrytutorials.array;

import java.util.Scanner;

public class TwoDimensionalArray2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the size of rows");
		int m = scanner.nextInt();
		System.out.println("enter the size of coloumns");
		int n = scanner.nextInt();
		int arr1[][] = new int[m][n];
		System.out.println("enter the elements of an array");
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				arr1[i][j] = scanner.nextInt();
			}

		}
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				System.out.print(arr1[i][j] + " ");
			}
			System.out.println();
		}
         System.out.println("square of array1 is ");
		int arr2[][] = new int[m][n];
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				arr2[i][j] = arr1[i][j] * arr1[i][j];
				System.out.print(arr2[i][j] + " ");
			}
			System.out.println();
		}
	}

}
