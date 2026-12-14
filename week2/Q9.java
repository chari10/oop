package week2;


interface class Runable{
	void run() {
		
	}
}

class car extends Runable{
@Override
     void run() {
	   System.out.println("car");
	
}
}



public class Q9 {
	public static void main(String []args) {
		car c1 = new car();
		c1.run();
	}

}
