package com.codewithpavani.arrays;


public class EvenDigits {

	public static void main(String[] args) {
		int[] arr = {23, 6, 7, 8, 12, 24, 9};
		int ans = findNumbers(arr);
		System.out.println(ans);
		int n=12385;
		System.out.println(digits(n));
		

	}
	
	static int findNumbers(int[] nums) {
		int count =0;
		for(int i = 0; i< nums.length; i++) {
			 
				if(nums[i] % 2==0) {
					int ele = nums[i];
					count ++;
					System.out.print(ele+ " ");
				}
				
			}
	
		return count;
	}
	
	static int digits(int num) {
		int count= 0;
		while(num >0) {
			//count++;
			 num=num/10;
			 count++;
			}
		return count;
	}

}
