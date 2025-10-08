package com.codewithpavani.arrays;

import java.util.Arrays;

public class MultiDimension {
	public static void main(String[] args) {
		//int[][] arr= new int[2][2];
		int[][] arr = {
				{1,2},
				{3,4}
		} ;
		for(int i= 0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length;j++) {
				System.out.print(arr[i][j]+ " ");
			}
			System.out.println();
			
		}
		for(int[] a : arr) {
			System.out.println(Arrays.toString(a));
		}
	}

}
