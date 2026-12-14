package week2;


class Vehicle{
	void start() {
		
	}
	
}

class Car extends Vehicle{
	
@Override
void start() {
	System.out.println("Car started");
}

	
	
}

public class Q1 {
	public static void main(String[] args) {
		
		Car c1 = new Car();
		
	
		c1.start();
		
		
	}

}
