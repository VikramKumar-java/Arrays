package com.hrytutorials.array;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDimensionalArray3 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the size row of 1st array");
		int rowSize = scanner.nextInt();
		int arr[][] = new int[rowSize][];
		for (int i = 0; i < rowSize; i++) {
			System.out.println("enter the size column of 1st array" + i);
			int colSize = scanner.nextInt();
			arr[i] = new int[colSize];
			System.out.println("enter the values of coloumn:" + i);
			for (int j = 0; j < colSize; j++) {
				arr[i][j] = scanner.nextInt();
			}
		}
		System.out.println("enter the size row of 2nd array:");
		int rowSize1 = scanner.nextInt();
		int arr2[][] = new int[rowSize1][];
		for (int i = 0; i < rowSize1; i++) {
			System.out.println("enter the size column of 2nd array" + i);
			int colSize1 = scanner.nextInt();
			arr2[i] = new int[colSize1];
			System.out.println("enter the values of coloumn:" + i);
			for (int j = 0; j < colSize1; j++) {
				arr2[i][j] = scanner.nextInt();
			}
		}
		int arr3[][] = new int[rowSize][];
		for (int i = 0; i < rowSize; i++) {
			arr3[i] = new int[arr[i].length];
			for (int j = 0; j < arr[i].length; j++) {
				if (arr[i][j] == arr2[i][j])
					arr3[i][j] = 1;
				else
					arr3[i][j] = 0;
			}
		}

		for (int i = 0; i < rowSize; i++) {
			System.out.println(Arrays.toString(arr[i]));
		}
		for (int i = 0; i < rowSize1; i++) {
			System.out.println(Arrays.toString(arr2[i]));
		}
		for (int i = 0; i < rowSize1; i++) {
			System.out.println(Arrays.toString(arr3[i]));
		}


	}
}
