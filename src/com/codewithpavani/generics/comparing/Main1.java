package com.codewithpavani.generics.comparing;

public class Main1 {

	public static void main(String[] args) throws CloneNotSupportedException {
		Human pavani=new Human(22,"pavani");
		//Human human=new Human(pavani);
		
		Human human=(Human)pavani.clone();
		
		
		System.out.println(human.age + " " + human.name);
	

	}

}
