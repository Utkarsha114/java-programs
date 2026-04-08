package p2;

public class Exception_class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int b=0;
		try {
			int age=10;
			if(age <18) {
				throw new ArithmeticException("Not Eligible");
			}
		}
		catch (ArithmeticException e) {
			System.out.println("Handled");
		}
		
		
	}
		
	

}


