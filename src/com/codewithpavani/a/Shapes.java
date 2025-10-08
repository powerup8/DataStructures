package com.codewithpavani.a;

public class Shapes {
	  void area() {
		System.out.println("I am in shapes");//class is also having same method is area is called overriding
	}		
	  
	   //early binding
	  //final void area() {
		//	System.out.println("I am in shapes");//class is also having same method is area is called overriding
		//}	
	  // final keyword is also used to prevent inheritance
		// static methods can inherit but cannot override
	  //override depends on objects static doesnot depend on objects hence static cannot override

}
