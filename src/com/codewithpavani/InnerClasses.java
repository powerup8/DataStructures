package com.codewithpavani;

public class InnerClasses {
	static class Test{
		String name;
		Test(String name){
			this.name=name;
		}
		
	}
	
	InnerClasses(){
		
	}
	

	public static void main(String[] args) {
	Test a=new Test("pavani");
	Test b=new Test("pallavi");

	}

}
