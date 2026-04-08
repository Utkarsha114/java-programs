package p2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class List_classes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		List <Integer> list = new ArrayList<>();
//		list.add(10);
//		list.add(20);
//		//duplicates allowed
//		// order is maintained
//		list.add(30);
//		list.add(20);
//		list.add(1,2);   //adding element '2' in the 1st position
//		System.out.println(list);  // [10, 2, 20, 30, 20] 
//		System.out.println(list.get(3));  //20
//		System.out.println(list.remove(2));  //30
//		System.out.println(list);
//		
//		
//		List <Integer> l1 = new LinkedList<>();  //doubly linkedlist
//		l1.add(10);
//		l1.add(20);
//		l1.add(30);
//		l1.add(40);
//		l1.add(20);
//		System.out.println(l1);
		
		
		
//		Vector<Integer> v=new Vector<>();
//		v.add(10);
//		v.add(20);
//		v.add(20);
//		v.add(10);
//		// thread safe
//		 //works like arrayList
//		System.out.println(v);

		
		// stack extends vector
		Stack <Integer> s= new Stack<>();
		s.push(20);
		s.push(10);
		System.out.println(s);
		System.out.println(s.pop());
		System.out.println(s);
		System.out.println(s.peek()); //element present at the top
		
		
		
	}

}
