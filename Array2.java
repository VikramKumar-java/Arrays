package com.hrytutorials.array;

import java.util.Arrays;
import java.util.Scanner;

public class Array2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the size of an array1");
		int n = scanner.nextInt();
		String[] arr1 = new String[n];

		System.out.println("enter the elements of an array1");
		for (int i = 0; i < n; i++) {
			arr1[i] = scanner.next();
		}
		System.out.println("enter the size of an array2");
		int m = scanner.nextInt();
		String[] arr2 = new String[m];
		System.out.println("enter the elements of an array2");
		for (int i = 0; i < m; i++) {
			arr2[i] = scanner.next();
		}
		String arr3[] = new String[arr1.length + arr2.length];
		for (int i = 0; i < arr1.length; i++) {
			arr3[i] = arr1[i];
		}
		for (int i = 0; i < arr2.length; i++) {
			arr3[i + arr1.length] = arr2[i];
		}
		System.out.println("input1:" + Arrays.toString(arr1));
		System.out.println("input2:" + Arrays.toString(arr2));
		System.out.println("output:" + Arrays.toString(arr3));
		scanner.close();
	}

}
