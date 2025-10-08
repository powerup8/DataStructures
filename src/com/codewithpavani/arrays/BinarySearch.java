package com.codewithpavani.arrays;

public class BinarySearch {

	public static void main(String[] args) {
		int[] nums= {1,2,3,4,5,17,18,23,34,56,67,78};
		int k =3;
		int[] nums1 = {98,87,76,65,54,43,33,22,11,10,8,7,6,4};
		int k1 = 65;
		
		System.out.println(binarySearch(nums, k));
		System.out.println(binarySearch2(nums1, k1));
		
		

	}
	
	
	static int binarySearch(int[] arr, int key) {
		int start=0;
		int end = arr.length-1;
		
		
		while(start <= end) {
			//int mid =(start + end)/2;
			int mid = start + (end - start)/2;
			if(arr[mid] == key) {
				return mid;
			}else if(key > arr[mid]) {
				start = mid+1;
			}else {
				end = mid-1;
			}
			
		}
		return -1;
		
	}
	
	static int binarySearch2(int[] arr, int key) {
		int start=0;
		int end = arr.length-1;
		
		
		while(start <= end) {
			//int mid =(start + end)/2;
			int mid = start + (end - start)/2;
			if(arr[mid] == key) {
				return mid;
			}else if(key > arr[mid]) {
				end = mid-1;
			}else {
				start = mid+1;
			}
			
		}
		return -1;
		
	}
	
	static void binarySearch3(int[] arr, int key) {
		int s=0;
		int e = arr.length-1;
		if(arr[s]<arr[e]) {
			System.out.println("Asecnding order");
			
		}else {
			System.out.println("Descending ordesr");
		}
		
	}


}
