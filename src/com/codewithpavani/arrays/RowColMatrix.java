package com.codewithpavani.arrays;

import java.util.Arrays;

public class RowColMatrix {

	public static void main(String[] args) {
		int[][] nums = {
				{1,2,3},
				{12,13,14},
				{22,23,24}
		};
		int t = 20;
		System.out.println(Arrays.toString(search(nums, t)));

	}
	
	static int[] search(int[][] matrix, int target) {
		int r = 0; 
		int c = matrix.length-1;
		
		while(r < matrix.length && c >=0) {
			if (matrix[r][c] == target){
				return new int[] {r,c};
			}else if(matrix[r][c] < target) {
				r++;
			}else {
				c--;
			}
		}
		return new int[] {-1,-1};
	}
	
	
	

}
