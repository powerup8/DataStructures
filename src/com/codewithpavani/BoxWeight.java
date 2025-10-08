package com.codewithpavani;

public class  BoxWeight extends Box{
	double weight;
	
	BoxWeight(){
		this.weight=-1;
		
	}
	BoxWeight(double l, double h, double w, double weight){
		super(l,h,w); // call the parent class constructor
		this.weight=weight;
		
		
		System.out.println(super.l);
		System.out.println(this.h);
	}

}
