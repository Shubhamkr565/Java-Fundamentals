package com.Demo;

public class Demo {

	public static void main(String[] args) {
		
		
		MyDynamicArray m1 = new MyDynamicArray(10);
		
		m1.add(10);
		m1.add(20);
		m1.add(30);
		m1.add(40);
		m1.add(50);
		m1.add(60);
		m1.add(70);
		m1.add(80);
		m1.add(90);
		m1.add(100);
		m1.add(110);
		
		m1.remove(4);
		
		System.out.println(m1.get(6));
		
		m1.clear();
		System.out.println(m1.isEmpty());
		System.out.println(m1.size());
		System.out.println(m1.capacity());
		m1.display();
		
	}
}
