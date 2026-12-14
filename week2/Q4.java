package week2;



interface Flyable {
	void fly();
}

class Animal {
	void eat() {
		System.out.println("Animal is eating");
	}
}

class Bird implements Flyable {
	public void fly() {
		System.out.println("Bird is flying");
	}
}

class Eagle extends Animal implements Flyable {
	public void fly() {
		System.out.println("Eagle is flying high");
	}
}

public class Q4 {
	public static void main(String[] args) {
		Eagle e1 = new Eagle();
		e1.eat();
		e1.fly();
	}
}