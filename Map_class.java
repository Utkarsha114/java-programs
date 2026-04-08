package p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Map_class {

	//public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// one null value allowed with key
		// duplicate key are not allowed
		//multiple duplicate values are allowed
		// unordered
		/* Map<Integer, String> map= new HashMap<>();
		map.put(1, "Pratik");
		map.put(3,"Utkarsha");
		map.put(2,"Riya");
		map.put(null,"Riya");
		map.put(2,null);
		map.put(null,null);
		System.out.println(map); */
		
		
		
		//order maintain
		// no null values allowed
		/* Map<Integer, String> map1= new LinkedHashMap<>();
		map1.put(12, "abc");
		map1.put(19,"xyz");
		map1.put(null,null);
		map1.put(2,null);
		System.out.println(map1); */
		
		
		
		//no null values are allowed
		//key cannot be null. values can be null
		/* Map<Integer, String> map2 = new TreeMap<>();
		map2.put(2, null);
		map2.put(1, null);
	//	map2.put(null,"xyz");    //java.lang.NullPointerException 
		map2.put(19,"xyz");
		System.out.println(map2); */
		
		/* Hashtable<Integer, String> map3 = new Hashtable<>();
	
		//thread safe
//		map3.put(20, null);   //null is not allowed
		map3.put(10, "abc");
		map3.put(13, "a");
		System.out.println(map3); */
		
		
		
		
		// sorting concepts
		// a class named collections in java.util
		
		
//		
		
		
		
		// example 
		//public static 
		
//				isLetter -> returns boolean
//				
//				if( ch{[])>A and Z or a to z then 
//				return if they are letter or not 
//				}
//				return type
		
						
		
		
		
		
		
		
//		List <String> list1 = new ArrayList<>();
//		list1.add("add");
//		list1.add("sub");
//		System.out.println(list1);
//		Collections.sort(list1);
//		System.out.println(list1);
//		Collections.reverse(list1);
//		System.out.println(list1);
		
		
		
		
		
		// remove duplicate elements  from list above-  HW
		
	}
	
//	char ch= 'H';
//	if ((ch >='A' && ch<='Z') || (ch>='a' && ch<='z')) {
//		System.out.println(isAlphabet(ch));
//	} else {
//	System.out.println("Not a alphabet");
//	}
	
	
	
	
	
	
	String name ="He@l@l#o";
	char[] ch=name.toCharArray();
	int first=0;
	int last=ch.length-1;
	
	while(first<last) {
		if(!is(ch[first])) {
			first++;
		}
		else if (is(ch[last])) {
			last--;
		}
		else {
			char temp = ch[first];
			ch[first]= ch[last];
			ch[last]=temp;
			
			first++;
			last --;
		}
	}
	
	
	
	System.out.println(name);
	//System.out.println(ch);
	
	

}  
public static Boolean is(char ch) {
	// TODO Auto-generated method stub
		return ((ch >='A' && ch<='Z') || (ch>='a' && ch<='z'));
	}
	

}


