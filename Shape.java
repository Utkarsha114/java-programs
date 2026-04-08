package p1;

abstract class Shapes {
	abstract void area();
	void display() {
		System.out.println("Area of Shapes!");
	}
}
	
class Rectangle extends Shapes{
	void area() {
		System.out.println("Area of rectangle!");
	}
}
class Square extends Shapes{
	void area() {
		System.out.println("Area of Square!");

	}
}
class Shape{
	
public static void main(String[] args) {
		Rectangle r1= new Rectangle();
		r1.area();
		r1.display();

		Square s1= new Square();
		s1.area();
		s1.display();
	}

}

//rectangle, square  l*b
//area(), 