package p2;

public class Super_Class {

	int a;

	void show(int a) {
		this.a=a;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

class Child extends Super_Class {
	int a=120;
	void see(int a) {
		//this.a=a;
		super.a=a;
	}
	void display() {
		System.out.println(a);
	}
	public static void main(String args[]) {
		Child c1=new Child();
		c1.show(12);
		c1.see(30);
		c1.display();
	}
}

//super used in inheritance
//this is used in local variable of local class 