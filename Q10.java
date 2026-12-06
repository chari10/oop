package week1;
import java.util.Scanner;


public class Q10 {
	public static void main(String[] args) {
		Scanner number = new Scanner(System.in);
		System.out.println("Enter the price of the iteam");
		double iteam =number.nextDouble();
		System.out.println("Enter the quantity of iteam");
		int quantity = number.nextInt();
		
		double total_price = iteam * quantity;
		
		System.out.println("The total price of iteam:"+total_price);
		
		
		
		
		
		
		
	}

}
