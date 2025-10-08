package com.codewithpavani.abstractDemo;

public class Main {

	public static void main(String[] args) {
		Son s= new Son(22);
		s.career();
		s.partner();
		s.normal();
		s.hello();
		
		Daughter d = new Daughter(23);
		d.career();
		d.partner();
		d.normal();
		d.hello();
		// you cannot create an object for an abstract class
		// static methods cannot  overriden
		Parent.hello();
		//Parent p = new Parent(32);
		

	}

}
