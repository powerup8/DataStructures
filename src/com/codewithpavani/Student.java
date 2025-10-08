package com.codewithpavani;
public class Student{
	int rolno;
	String name;
	float marks;
	Student(int rolno, String name, float marks){
		this.rolno=rolno;
		this.name=name;
		this.marks=marks;
			
	}
	public static void main(String[] args) {
		Student s1=new Student(1,"surekha",10.0f);
		s1.greeting();
		System.out.println("roll no : " + s1.rolno);
		System.out.println("name : " + s1.name);
		System.out.println("marks : " + s1.marks);
		
		
		Student s2 =new Student(2,"pavani",12.0f);
		s2.greeting();
		System.out.println("roll no : " + s2.rolno);
		System.out.println("name : " + s2.name);
		System.out.println("marks" + s2.marks);
		Student s3=new Student(3,"khasim",13.0f);
		s3.greeting();
	
		
		
	}
	void greeting() {
		System.out.println("Hello This is "+ name);
		System.out.println("roll no : " + rolno);
		System.out.println("name : " + name);
		System.out.println("marks" + marks);
	}
}



