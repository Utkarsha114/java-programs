package p2;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Queue_class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Queue <Integer> q = new LinkedList<>();
				//Hashqueue
				//priority queue
				//arraydequeue
				// dequeue
				//linkedlist
		// FIFO or LILO mechanism
		
//		q.add(10);
//		q.add(20);
//		q.add(30);
//		System.out.println(q);
//		System.out.println(q.poll());  //10
//		System.out.println(q.poll());  //20
//		System.out.println(q);
		
		
//		Queue<Integer> q1 = new PriorityQueue<>();
//		q1.add(100);
//		q1.add(40);
//		q1.add(30);
//		System.out.println(q1);
//		System.out.println(q1.poll());  //30 as per priority
//		System.out.println(q1.poll());  //40 as per priority
//		System.out.println(q1);   // 100
//		
//		
//		Queue<String> q1 = new PriorityQueue<>();
//		q1.add("C");
//		q1.add("A");
//		q1.add("a");
//		//As per ASCII values
//		System.out.println(q1);
//		System.out.println(q1.poll());  //A as per priority
//		System.out.println(q1.poll());  //C as per priority
//		System.out.println(q1);   // a
		
		
		
		ArrayDeque <Integer> aq = new ArrayDeque<>();
		// double ended- means work as stack and queue
		//offer- add 
		
		aq.add(10);
		aq.addFirst(2);
		aq.addLast(21);
		aq.offer(30);
		aq.addLast(20);
		aq.push(233);
		System.out.println(aq);
		System.out.println(aq.poll());
		System.out.println(aq);
		System.out.println(aq.poll());
		System.out.println(aq);
		System.out.println(aq.pop());
		System.out.println(aq);
		
		
		//why offer and push work after addLast
		
		
		
		
	}

}
