// parameterized constructor 

package p1;
class Studentss{
	int id;
	
	Studentss(int a){
		id=a;
	}
	void display(Studentss s2) {
		System.out.println(id);
	}
}
public class Constructor {

	 Constructor() {
		// TODO Auto-generated constructor stub
		 System.out.println("Hello");
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Constructor c1=new Constructor();
		Studentss s2= new Studentss(12);
		s2.display(s2);
	}

}
