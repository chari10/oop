package week2;

class Animal{
	Animal() {
	System.out.println("Aniaml created");
}
}

class Dog extends Animal{
	 Dog() {
	super();
	System.out.println("Dog created");
}
}
public class Q5 {
	public static void main(String[]args) {
		
		Dog d1 = new Dog();
		
	}

}
