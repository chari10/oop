package week2;

abstract class Shape{
	abstract void area();
		
	
}

class Circle extends Shape{
	void area() {
		
		System.out.println("circle ");
		
	}
	
}

class Rectangle extends Shape{
	void area() {
		System.out.println("rectangle");
		
		
	}
	
	
	
}





public class Q7 {
	public static void main(String[] args) {
		Circle c1 = new Circle();
		Rectangle r1 = new Rectangle();
		c1.area();
		r1.area();
		
	}

}
