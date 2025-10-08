package com.codewithpavani.abstractDemo;

public abstract class Parent {
	int age;
	
	Parent(int age){
		this.age=age;
	}
	
	static void hello() {
		
		System.out.println("Hello");
		
	}
	
	 void normal() {
		System.out.println("This is normal method");
	}
	abstract void career();
	abstract void partner();
	

}
