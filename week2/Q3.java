package week2;

class Animal{
	void sound() {
		
	}
	
	
}

class Dog extends Animal{
@Override
void sound() {
	System.out.println("Bark");
}
	
}
class Cat extends Animal{
@Override

void sound() {
	System.out.println("Meow");
}
}






public class Q3 {
	public static void main(String[] args) {
		Dog d1 = new Dog();
		Cat c1 = new Cat();
		d1.sound();
		c1.sound();
	}

}
