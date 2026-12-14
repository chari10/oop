package week2;

class vehicle{
	void start() {
		System.out.println("vehicle start");
		
		
		
	}
}
class car extends vehicle{
@Override
   void start() {



    super.start();
    
     System.out.println("car start ");
}
}




public class Q6 {
	public static void main(String[] args) {
		car c1 = new car();
		c1.start();
		
	}
}


