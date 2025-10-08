package com.codewithpavani.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Main {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		List<Integer> list2 = new LinkedList<>();
		list.add(4);
		list2.add(56);
		list.add(45);
		list.add(46);
		list2.add(100);
		System.out.println(list);
		System.out.println(list.size());
		System.out.println(list2);
		// arraylist is not synchronised
		//arraylist is faster
		//multiple threads can access
		//single thred can access 
		List<Integer> vector = new Vector<>();
		vector.add(50);
		vector.add(1);
		vector.add(2);
		vector.add(3);
		vector.add(4);
		vector.add(5);
		vector.add(6);
		vector.add(7);
		vector.add(8);
		vector.add(9);
		vector.add(10);
		vector.add(11);
		vector.add(12);
		vector.add(13);
		vector.add(14);
		vector.add(15);
		vector.add(16);
		vector.add(17);
		System.out.println(vector);
		System.out.println(vector.size());
		
		


	}

}
