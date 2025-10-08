package com.codewithpavani.interfaces;

public class Main1 implements B {


	@Override
	public void fun() {
	System.out.println("fun");
		
	}

	@Override
	public void greet() {
		System.out.println("greet");
		
	}
	public static void main(String[] args) {
		Main1 m = new Main1();
		A.greeting();
	}

}
