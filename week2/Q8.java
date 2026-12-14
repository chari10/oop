package week2;

abstract class Appliance{
	
	void turnOn() {
		System.out.println("on");
	}
	abstract void operate();
}

class washingmachine extends Appliance{
	void operate() {
		System.out.println("operate");
	}
	
	
	
}




public class Q8 {
	public static void main(String[] args) {
		washingmachine w1 = new washingmachine();
		w1.turnOn();
		w1.operate();
	}

}
