package com.codewithpavani.arrays;

public class LinearSearch {

	public static void main(String[] args) {
		int[] nums = {1,4,5,7,8,9};
		int t=8;
		int ans= linearSearch(nums, t);
		System.out.println(ans);
		 
		

	}
	// search in the array
	//otherwise if item not found return -1
	static int linearSearch(int[] arr, int target) {
		if(arr.length == 0) {
			return -1;
		}
		// run a for loop
		for( int i=0;i<arr.length;i++) {
			int ele= arr[i];
			if(ele == target) {
				return i;
			}
		}
		return -1 ;
	}
	
	
	
		// this line will execute if none of the return statements above have executed
		// hence the target not found
	

}
