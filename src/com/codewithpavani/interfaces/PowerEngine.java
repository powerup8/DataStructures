package com.codewithpavani.interfaces;

public class PowerEngine implements Engine{

	@Override
	public void start() {
		System.out.println("poer engine start");
		
	}

	@Override
	public void stop() {
		System.out.println("poer engine stop");
		
	}

	@Override
	public void acc() {
		System.out.println("poer engine accelerate");
		
	}

}
