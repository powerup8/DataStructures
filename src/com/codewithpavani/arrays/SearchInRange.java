package com.codewithpavani.arrays;

public class SearchInRange {

	public static void main(String[] args) {
		
		int[] nums = {1,4,5,7,8,9};
		int t=8;
		int s=1,e=4;
		int ans= linearSearch(nums, t, s, e);
		System.out.println(ans);
		

	}
	static int linearSearch(int[] arr, int target, int start, int end) {
		if(arr.length == 0) {
			return -1;
		}
		// run a for loop
		for( int i=start;i<=end;i++) {
			int ele= arr[i];
			if(ele == target) {
				return i;
			}
		}
		return -1 ;
	}

}
