package p1;
interface Father{
	void Driving();
}
interface Mother{
	void cooking();
}
class Son implements Father,Mother{
	public void Driving() {
		System.out.println("Father is good at Driving");
		
	}
	public void cooking() {
		System.out.println("Mother is good at Cooking");
		
	}
}
public class Multiple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Son s=new Son();
		s.cooking();
		s.Driving();
	}

}
