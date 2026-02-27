package com.hrytutorials.array;

import java.util.Arrays;
import java.util.Scanner;

public class Array5 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the size of an array");
		int a = scanner.nextInt();
		String arr[] = new String[a];
		System.out.println("enter the elements of an array");
		for (int i = 0; i < a; i++) {
			arr[i] = scanner.next();
		}
		String minLength = arr[0];
		int index = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].length() < minLength.length()) {
				minLength = arr[i];
				index = i;
			}
		}
		String rev[]=new String[arr.length];
		for(int i =0 ; i<arr.length ;i++) {
		   rev[arr.length-i-1]=arr[i];
		}
		System.out.println("intput:" + Arrays.toString(arr));
		System.out.println("output:" + minLength);
		System.out.println("outputIndex:" + index);
		System.out.println(Arrays.toString(rev));

	}
}
