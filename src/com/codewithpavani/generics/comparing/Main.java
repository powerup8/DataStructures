package com.codewithpavani.generics.comparing;

public class Main {
	public static void main(String[] args) {
		Student s1 = new Student(12,12.9f);
		Student s2 = new Student(23,56.9f);
		
		if(s1.compareTo(s2)) < 0 {
			System.out.println("S1 has more mrks");
		}
		
	}

}
