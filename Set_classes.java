package p2;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Set_classes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set<String> set = new HashSet<>();
		//no duplicates allowed
		// no insertion order is maintained
		set.add("ABC");
		set.add("A");
		set.add("B");
		set.add("ABC");
		System.out.println(set);
		
		
		LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
		//maintains insertion order
		//no duplicates are allowed
		lhs.add(10);
		lhs.add(20);
		lhs.add(30);
		lhs.add(10);
		System.out.println(lhs);
		
		
		Set<Integer> tree = new TreeSet<>();
		//sorting order is maintained in Asc and desc
		// implements sorted set
		// no duplicates 
		tree.add(10);
		tree.add(200);
		tree.add(30);
		tree.add(200);
		System.out.println(tree);
		
		
	
	}

}
