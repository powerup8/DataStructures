package com.codewithpavani.interfaces;

public interface A {
	void fun();
	
	
	static void greeting() {
		System.out.println("Hey i am in static method");
	}
	
	default void fun1() {
		System.out.println("I am in A");
	}

}
