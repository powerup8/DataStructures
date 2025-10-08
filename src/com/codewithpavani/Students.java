package com.codewithpavani;

public class Students{
	   static int rolno;
	   static String name;
	  Students(int rolno, String name){
	    this.rolno=rolno;
	    this.name=name;
	  }
	  public static void main(String[] args){
	    
	    Students s1=new Students(1, "Pavani");
	    s1.greeting();
	    Students s2=new Students(2, "Surekha");
	    s2.greeting();
	    Students s3=new Students(3, "Pallavi");
	    s3.greeting();
	    Students s4=new Students(4, "Khasim");
	    s4.greeting();
	    Students s5=new Students(5, "Jyothi");
	    s5.greeting();
	    Students s6=new Students(6, "Sowmya");
	    s6.greeting();
	    Students s7=new Students(7, "Sameena");
	    s7.greeting();
	    Students s8=new Students(8, "Surekha");
	    s8.greeting();
	    Students s9=new Students(9, "Prabha");
	    s9.greeting();
	    Students s10=new Students(10, "Harika");
	    s10.greeting();
	    

	  }
	  public static void greeting(){
	    System.out.println("Hii, This is "+ name);
	    System.out.println("I am having a roll.no "+ rolno);
	  }
	  
	}
