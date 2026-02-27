package com.hrytutorials.array;

import java.util.Arrays;
import java.util.Scanner;

public class Array3 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the size of an array");
		int a = scanner.nextInt();
		int arr1[] = new int[a];
		System.out.println("enter the elements of an array");
		for (int i = 0; i < a; i++) {
			arr1[i] = scanner.nextInt();
		}
		int largestNumber = arr1[0];
		int largestIndex = 0;
		for (int i = 0; i < a; i++) {
			if (largestNumber < arr1[i]) {
				largestNumber = arr1[i];
				largestIndex = i;
			}

		}
		System.out.println("intput:" + Arrays.toString(arr1));
		System.out.println("output:" + largestNumber);
		System.out.println("output:" + largestIndex);
		scanner.close();

	}

}
