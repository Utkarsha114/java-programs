package p2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

public class collections_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/* ArrayList <Integer> lis = new ArrayList<>();
		lis.add(10);
		lis.add(2);
		lis.add(31);
		lis.add(31);
		System.out.println(lis); */
		
		//Above example shows that-
		//order is not maintained- unordered
		//duplicates are allowed
		//lis is a variable. Any other word can be used
		
		
		
		
		//we can take HashSet also instead of set
		/* Set<String> set = new HashSet();
		set.add("A");
		set.add("B");
		set.add("C");
		set.add("C");
		System.out.println(set); */
		
		//Above example shows that-
		//no order is maintained
		// no duplicates are allowed
		
		
		Queue <Integer> q = new PriorityQueue();
		//FIFO
		q.add(10);
		q.add(2);
		q.add(3);
		q.add(0);
		//now queue is sorted first then removed.
		System.out.println(q);
		System.out.println(q.poll()); // 0 is removed by sorted
		System.out.println(q);
		System.out.println(q.poll()); // 1 is removed by FIFO
		System.out.println(q.poll()); // 1 is removed by FIFO
		
		
		
		
	}

	


}








