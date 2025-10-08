package com.codewithpavani;

public class Main1 {

	public static void main(String[] args) {
		Box box =new Box();
		System.out.println(box.h + " " + box.l + " " + box.w);
		Box b1=new Box(23);
		System.out.println(b1.h+ " " + b1.l );
		BoxPrice b2=new BoxPrice();
		b2.price=5;
		b2.weight=12;
		b2.l=23;
		System.out.println(b2.price);
		System.out.println(b2.weight);
		System.out.println(b2.l);

	}

}
