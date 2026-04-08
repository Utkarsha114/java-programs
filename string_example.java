package p2;

public class string_example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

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
		System.out.println(ch);
		
		

	}  
	public static Boolean is(char ch) {
		// TODO Auto-generated method stub
			return ((ch >='A' && ch<='Z') || (ch>='a' && ch<='z'));
		
		}
		

	
	


	}


