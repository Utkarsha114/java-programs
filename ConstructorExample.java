// constructor
//1)No return type
// 3 types - default, parameyrized, non-prameterized
//multiple constructors in on class
//


package p1;
class Studentsss{
	int id;
	String name;
	Studentsss(int a, String name){
		id=a;
		this.name=name;
	}
	
	void display() {
		System.out.println(id + " " +name);
	}
}
public class ConstructorExample {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Studentsss s1=new Studentsss(1,"ABC");
		s1.display();

	}

}
