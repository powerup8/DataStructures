package com.codewithpavani.collections;

public class Basic {
	enum Week{
		Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday
		//these are enum constants
		//public static and final
		//since its final you can create child enums
		//type is week
		
	}
	
	Basic(){
		System.out.println("Constructor called for " + this.toString());
	}
	//this is not public or protected, only private or default
	// why? we dont want to create new objects
	//this is not enum concept
	
	
	public static void main(String[] args) {
		Week week;
		week = Week.Wednesday;
		
		System.out.println(week.valueOf("Wednesday"));
		
		System.out.println(week.ordinal());
		
		
		
		//for(Week day: Week.values()){
			//System.out.println(day);
			
		//}
		
	}

}
