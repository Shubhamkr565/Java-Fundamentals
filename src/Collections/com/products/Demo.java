package com.products;

import java.util.LinkedList;
import java.util.Queue;

public class Demo {

    public static void main(String[] args) {
    	
    	Queue<Integer> queue = new LinkedList<>();

		queue.offer(10);
		queue.offer(20);
		queue.offer(30);
		queue.offer(40);
		queue.offer(10); //duplicate
		queue.offer(null); //null
		queue.offer(null); //duplicate null
		
		System.out.println(queue.size());
		
		System.out.println(queue);
		
		while(!queue.isEmpty()) {
			
			System.out.println(queue.poll());
			
			
		}
		
		
		
    	
    }
}