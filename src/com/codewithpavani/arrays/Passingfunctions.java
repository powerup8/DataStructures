package com.codewithpavani.arrays;

import java.util.Arrays;

public class Passingfunctions {

	public static void main(String[] args) {
		int[] nums = {1,8,9,7,6};
		System.out.println(Arrays.toString(nums));
		change(nums);
		System.out.println(Arrays.toString(nums));
		

	}

	 static void change(int[] ar) {
		ar[0]=33;
		
	}

}
