package p2;

public class Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//string literal
		//immutable = not changeable
		String name = "Utkarsha";
		name = name + "Chumble";   // adding to different memory location
		System.out.println(name);
		
		
		//object for STringBuilder
		//mutable = changeable
		// not thread safe 
		StringBuilder sb = new StringBuilder("Java");
		sb.append("Programming");  //modified in memory.
		System.out.println(sb);
		
		
		
		//mutable = changable
		//thread safe 
		StringBuffer s = new StringBuffer ("");
	}

}




// n number of objects are created- when we save the data in the strings and modify it, then both (old + new) data is stored in memory separately. hence we cannot see any append method in string. basically we create a literal for the string( here- name literal)
// one object is modified- when we use string builder then the old and new data are stored in the same memory. means it is mutable (changeable). and we see append method in string builder. We create a object for string builder
// when we use string buffer then the same concepts as string builder is applied. the difference is string buffer is thread safe.
