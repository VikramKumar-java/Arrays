package com.hrytutorials.array;

import java.util.Arrays;
import java.util.Scanner;

public class Array4 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the size of an array");
		int a = scanner.nextInt();
		int arr[] = new int[a];
		System.out.println("enter the elements of an array");
		for (int i = 0; i < a; i++) {
			arr[i] = scanner.nextInt();
		}
		int max1 = arr[0];
		int largestIndex = 0;
		int max2 = arr[1];
		int index = 1;
		if (max1 > max2) {
			max1 = arr[0];
			max2 = arr[1];
		} else {
			max1 = arr[1];
			max2 = arr[0];
		}
		for (int i = 2; i < arr.length; i++) {
			if (max1 < arr[i]) {
				max1 = arr[i];
				largestIndex = i;
			} else if (max2 < arr[i]) {
				max2 = arr[i];
				index = i;
			}

		}
		System.out.println("first largest number:" + max1);
		System.out.println("second largest number" + max2);
		System.out.println("index:" + largestIndex);
		System.out.println("index:" + index);
		scanner.close();
	}

}
