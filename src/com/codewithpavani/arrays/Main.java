package com.codewithpavani.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int arr[] = new int[5];
		//arr[0]=1;
		//arr[1]=2;
		//int roll[] = {1,2,3,4,5};
		//for(int i = 0; i<arr.length; i++) {
			//arr[i]=scanner.nextInt();
			//1System.out.println(arr[i]);
		//}
		
		//System.out.println(arr[0]);
		//System.out.println(arr[1]);
		// int a[]; declaration of array
		//a[] = new int[2] initialisation : object is being created
		//compile time and run time-> dynamic memory allocation
		// null is not assigned to any primitives
		for(int num : arr) {
			System.out.print(num+" ");
		}
		System.out.print(Arrays.toString(arr));

	}

}
