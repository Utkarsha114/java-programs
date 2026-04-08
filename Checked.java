package p2;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Checked {
	
//	void readfile() throws FileNotFoundException {
//		FileReader fr= new FileReader("abc.txt");
//	}
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Checked c=new Checked();
//		try {
//			c.readfile();
//		
//		}
//		catch(IOException e) {
//			System.out.println("handled in main");
//		}
//	
	
	
	
	//Example 2
	void divide () throws ArithmeticException {
		//int a=10/0;
		throw new ArithmeticException("Not Eligible");
	}
	
public static void main(String[] args) {
//		// TODO Auto-generated method stub
		Checked c=new Checked();
		try {
			c.divide();
		
		}
		catch(ArithmeticException e) {
			System.out.println("Exception");
		}
//		
	
	
	try {
		int a=10/0;
	}
	catch (Exception e) {
		
		//below are the methods in Exception-
		
		//System.out.println(e.getMessage());
		// o/p-  / by zero
		
		
		//System.out.println(e.toString());
		//o/p-    java.lang.ArithmeticException: / by zero
		// gives class name and divide by zero
		
		
		//e.printStackTrace();
		//o/p-   java.lang.ArithmeticException: / by zero
		//at emp/p2.Checked.main(Checked.java:45)
		
		
		//System.out.println(e.getClass());
		//o/p-   class java.lang.ArithmeticException
	}
	
	}

}





