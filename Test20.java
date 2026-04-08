package p1;
interface PhonePay{
	void pay();
}

class Creditcard implements PhonePay{
	public void pay() {
		System.out.println("pay with credit card");
	}
}

class UpiPayment implements PhonePay {
	public void pay() {
		System.out.println("Pay with UPI");
	}
}


public class Test20 {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Creditcard c1=new Creditcard();
		c1.pay();
		
		UpiPayment u1=new UpiPayment();
		u1.pay();

	}

}
