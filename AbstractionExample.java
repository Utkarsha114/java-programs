//hiding implementation and showing essential details- abstraction
/* data hide- encapsulation
implementation hidden- abstraction */
 

package p1;
abstract class Vehicles{
	abstract void start();
	void stop() {
		System.out.println("Every vehicle stops");
	}
}
class Cars extends Vehicles{
	void start() {
		System.out.println("Car starts with key or button");
	}
}
class Bikes extends Vehicles{
	void start() {
		System.out.println("Vehicles start with key");
	}
}
class Tempo extends Vehicles{
	void start() {
		System.out.println("Tempo starts with key");
	}
}
public class AbstractionExample {

	public static void main(String[] args) {
		Cars c1=new Cars();
		c1.start();
		c1.stop();
		
		Bikes b1=new Bikes();
		b1.start();
		b1.stop();
		
		Tempo t1= new Tempo();
		t1.start();
		t1.stop();

	}

}
