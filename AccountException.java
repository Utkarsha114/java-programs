package p2;

public class AccountException {
	
	int arr[]= {10, 20, 30};
	int balance1=6000;
	
	void display(int amount) {
		try {
		if (amount >balance1) {
			throw new ArithmeticException ("Insufficient Balance");
			
		}
		balance1=balance1-amount;
		
		System.out.println("Withdraw successful");
	}
		catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		//multiple catch blocks can be added
		catch (ArrayIndexOutOfBoundsException t) {
			System.out.println(t.getMessage());
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AccountException b= new AccountException();
	b.display(450);
		
//		try 
//		{
//			b.display(5000);
//	}
//	catch (ArithmeticException e) {
//		System.out.println("Error");
//	}
	}

}



// complete yourself
//baance less then 500. then crete a manual exception