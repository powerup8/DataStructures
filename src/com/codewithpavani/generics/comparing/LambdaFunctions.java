package com.codewithpavani.generics.comparing;

import java.util.ArrayList;

public class LambdaFunctions {

	public static void main(String[] args) {
		ArrayList<Integer> a = new ArrayList<>();
		for(int i=0; i<5; i++) {
			System.out.println( a.add(i+1));
		}
		
		a.forEach((item) -> System.out.println(item * 2));

	}
	int sum(int a, int b) {
		return a + b;
	}

}
