package com.codewithpavani.abstractDemo;

public class Daughter extends Parent {
	
	Daughter(int age){
		super(age);
	}
	@Override
	public void career() {
		System.out.println("I am going to be  Doctor");
		
	}
	@Override
	public void partner() {
		System.out.println("I love prabhas");
	}
	

}
