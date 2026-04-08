package p2;

public class Static {

//	int id=10;
//	static String Institute_name="Mindscripts";
//	
//	void display() {
//		System.out.println(id + " " + Institute_name);
//	}
	
	
	
//	static void see() {
//		System.out.println("Hello!");
//	}
	
	
//Example of static block
//it is called at first. before main method
	static {
		System.out.println("we are in static block");
	}
	
	static void display() {
		System.out.println("display");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Static s= new Static();
//		s.id=10;
//		//s.Institute_name="Mind";
//		s.display();
//		
//		Static s1= new Static();
//		s1.id=11;
//		s1.display();
		
		//see();
		
		System.out.println("we are in main method");
		display();
		

	}

}

//class Abcd {
//	public static void main(String[] args) {
//		Static.see();
//	}
//}


//when the string is static then we can see that only one value is printed.
// means the static takes only one value. and not other for the same variable.
// whereas if we remove stsatic and create different objects of same variable, then it is correct 

//variable, method, also used in static block, in nested class


//access modifiers vs non-access modifiers 