package com.hrytutorials.array;

import java.util.Scanner;

public class ArrayAssignment {

	public static void main(String[] args) {
		int sum = 0;
		int avg =0;
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the size of n");
		int n = scanner.nextInt();
		int arr[] = new int[n];
		System.out.println("intilization of elements");
		for (int i = 0; i < n; i++) {
			arr[i] = scanner.nextInt();
			sum = sum + arr[i];
			avg=sum/arr.length;

		}
		System.out.println("array elements are:");
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println(sum);
		System.out.println(avg);
		scanner.close();
	}
}
