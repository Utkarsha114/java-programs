package p2;

//final cannot be extend, override.
//final class cannot be 
//final and static can be used together. eg: final static double pi=3.14;


class Abcd {
	void display() {
		System.out.println("Hello");
	}
}
public class Final extends Abcd {
//	final int a;
//
//	//using a constructor we are assigning value to final
//	//there is no type, return type for constructor.it has only access modifier.
//	Final(){
//		a=100;
//	}
	void display() {
		//System.out.println(a);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Final f=new Final();
		
		//System.out.println(f.a);
	}

}

// final= Final we are able to use with variable, class, method
// final variable does not allow to override the method
// final class does not allow inheritance


//static= we are not creating object, 
// static can be used with variable- we use to aassign value once for class, it is not able to refer object.
// static method- we are directly able to call wihout object creationn
// static block- we are able to create static block, static block always calls first, before main method.
// static is used with nested class as well






//final is used with method, variable, class

//static is a block, final is not a block.
//static is not used with class, it is used in nested.