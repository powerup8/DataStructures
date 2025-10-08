package com.codewithpavani;

public class Main {

	public static void main(String[] args) {
		Human pavani=new Human(22, "pavani", 10000, true);
		Human rahul=new Human(32, "rahul", 10000, false);
		Human rahul1=new Human(32, "rahul", 10000, false);
		System.out.println(Human.population);
		System.out.println(Human.population);
		System.out.println(Human.population);
		Main g=new Main();
		g.greeting();
		fun();


	}
	// if it is non static , belongs to an object
	void greeting() {
		System.out.println("hello world");
		fun();
	}
	
	static void fun() {
		Main g=new Main();
		g.greeting();
		
		//greeting();// you cant use this because it requires an instance
		// but the function you are using it in does not depend on instances
		
	}
	void fun2() {
		greeting();
	}


}
