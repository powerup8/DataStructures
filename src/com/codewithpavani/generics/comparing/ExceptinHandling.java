package com.codewithpavani.generics.comparing;

public class ExceptinHandling {

	public static void main(String[] args) {
		int a=2;
		int b =0;
		try {
			divide(a,b);
			
		}catch(ArithmeticException e) {
			System.out.println(e.getMessage());
			
		}finally {
			System.out.println("this will work anyways");
		}	
		
	
		
		

	}
	static int divide(int a, int b) throws ArithmeticException {
		if(b == 0) {
		throw new ArithmeticException();
		}
		
		 return a/b;
		
	}
	     

}
