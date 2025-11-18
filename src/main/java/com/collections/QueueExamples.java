package com.collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueExamples {

	public static void main(String[] args) {
		/*
		 * --> Queue [ FIFO, Interface]
		 *                 --PriorityQueue. -- Natural ordering
		 *                 --Deque[i] -- ArrayDeque[c] --insertion and deletion allows from bth ends, implementation done by ArrayDueue
		 * 
		 */
//		HashMap<String,String> map = new HashMap<>();
//		map.put("SRAVAN", "23");
//		map.put("DEVA", "26");
//		Set<String> keys = map.keySet();
//		Iterator<String> itr = keys.iterator();
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//		}
		
		
		Queue<Integer> q = new PriorityQueue<>();
		q.add(2);
		q.add(4);
		q.add(9);
		q.add(7);
		q.add(1);
		q.add(6);
		q.add(0);
		
		System.out.println(q);
//		for(int i:q) {
//			System.out.println(i+" ");
//		}
//		int headValue = q.peek();
//		System.out.println("HEAD VALUE "+headValue);
//		System.out.println(q);
//		
//		int poll=q.poll();
//		System.out.println("HEAD VALUE REMOVED "+poll);
//		System.out.println(q);
//		
		int headValue1 = q.peek();
		System.out.println("HEAD VALUE "+headValue1);
		System.out.println(q);
		int poll1 = q.poll();
		System.out.println(poll1);
		int poll2=q.poll();
		System.out.println(poll2);
		int poll3=q.poll();
		System.out.println(poll3);
		int poll4=q.poll();
		System.out.println(poll4);
		q.offer(12);
		System.out.println(q);
		
		
		Deque<Integer> d = new ArrayDeque<>();
//		d.add(10);
//		System.out.println(d.isEmpty());
//		d.remove();
//		System.out.println(d.isEmpty());
		
		d.push(20);
		d.push(60);
		d.push(30);
		d.push(1);
		System.out.println(d);
		System.out.println(d.peek());
		
		d.clear();
		
		d.offer(20);
		d.offer(60);
		d.offer(30);
		d.offer(1);
		System.out.println(d);
		System.out.println(d.peek());
		System.out.println(d.peekLast());
		System.out.println(d.pollLast());
		System.out.println(d);
		
		
		

	}

}
