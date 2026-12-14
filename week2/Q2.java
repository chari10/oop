package week2;

class Person{
	void displayInfo() {
		
	}
}
class Employee extends Person{
	void displayRole() {
		
	}
	
}
class Manager extends Employee {
	void displayDepartment() {
}
}

public class Q2 {
	public static void main(String[] args) {
		Manager m1 = new Manager();
		m1.displayInfo();
		m1.displayRole();
		m1.displayDepartment();
	}
}


