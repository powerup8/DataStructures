package com.codewithpavani.arrays;

public class FindMin {

	public static void main(String[] args) {
		int[] nums = {111,32,33,44,65,6,7,8,9,10};
		
		System.out.println(min(nums));
		

	}
	
	static int min(int[] arr ) {
		  int min=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i] < min) {
				min= arr[i];
				
			}
			
		}
		return min;
		
	}

}
