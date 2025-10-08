package com.codewithpavani.generics;

import java.util.ArrayList;
import java.util.List;

public class CustomArrayList<T> extends Number {
	
	
	public static <E> void append(List<E> list, Class<E> cls) throws Exception{
		E ele = cls.newInstance();
		list.add(ele);
	}

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(4);
		//list.remove(0);
		list.add(30);
		System.out.println(list.size());
		System.out.println(list);
		

	}

	@Override
	public int intValue() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public long longValue() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public float floatValue() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public double doubleValue() {
		// TODO Auto-generated method stub
		return 0;
	}

}
