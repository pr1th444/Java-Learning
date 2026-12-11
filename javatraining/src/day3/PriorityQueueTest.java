package day3;

import java.util.*;

public class PriorityQueueTest {
	public static void main(String[] args) {
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		pq.add(30);
		pq.add(10);
		pq.add(50);
		pq.add(20);
		pq.add(40);
		
		System.out.println("ppp " +pq.peek());
		
		pq.remove(10);
		
		System.out.println("ppp " +pq.peek());
	}
}
