package com.codewithpavani;

public class StaticBlock {
	static int a=4;
	static int b;
	
	static {
		System.out.println("I am in static block");
		b=a*5;
		
	}
	
}
