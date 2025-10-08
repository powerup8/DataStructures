package com.codewithpavani.a;

public class Main {

	public static void main(String[] args) {
		Shapes s=new Shapes();
		// parent Shapes c = new Circle();
		Shapes c=new Circle();// parent obj = new child ();	 here which method will be called depends on child this is known as upcasting	
		Shapes t =new Triangle();// overriding
		Shapes sq=new Square();
		s.area();
	
		c.area();
		t.area();
		sq.area();
		
		

	}

}
