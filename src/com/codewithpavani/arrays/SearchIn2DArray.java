package com.codewithpavani.arrays;

import java.util.Arrays;

public class SearchIn2DArray {

	public static void main(String[] args) {
		int[][] arr= {
				{23,4,5,8},
				{3,5,6,34,67},
				{56,7,8,56}
		};
		int t= 34;
		int[] ans = search(arr, t);
		// format of return value {i, j}
		//int MAX = max(arr);
		System.out.println(Arrays.toString(ans));
		//System.out.println(search(arr, t));
		System.out.println(max(arr));
	

	}
	static int[] search(int[][] a, int target) {
		for(int i = 0; i< a.length; i++) {
			for(int j = 0; j<a[i].length; j++) {
				
				if(a[i][j]== target) {
					return new int[] {i, j} ;
					
				}
			}
		}
		return new int[] {-1, -1} ;
	}
	
	static int  max(int[][] a) {
		int max=a[0][0];// Integer.MIN_VALUE;
		for(int i = 0; i< a.length; i++) {
			for(int j =1 ; j<a[i].length; j++) {
				
				if(a[i][j] >max) {
					max=a[i][j];
					
					
					
				}
			}
		}
		return max;
	}

}
